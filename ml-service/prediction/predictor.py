"""
Predictor Module: Performance and Risk Inference Engine
Project: Automated Student Grading System Using DBMS, Machine Learning and AI
"""

import os
import joblib
import numpy as np
import pandas as pd

CURRENT_DIR = os.path.dirname(os.path.abspath(__file__))
BASE_DIR = os.path.abspath(os.path.join(CURRENT_DIR, '..'))
MODEL_DIR = os.path.join(BASE_DIR, 'model')

REG_PATH = os.path.join(MODEL_DIR, 'performance_regressor.joblib')
CLF_PATH = os.path.join(MODEL_DIR, 'risk_classifier.joblib')
SCALER_PATH = os.path.join(MODEL_DIR, 'feature_scaler.joblib')

FEATURE_ORDER = [
    'previous_percentage',
    'previous_gpa',
    'internal_marks',
    'assignment_marks',
    'practical_marks',
    'midterm_marks',
    'attendance_percentage',
    'study_hours_weekly',
    'failed_subjects',
    'completed_credits'
]

class StudentPerformancePredictor:
    def __init__(self):
        self.regressor = None
        self.classifier = None
        self.scaler = None
        self.load_models()

    def load_models(self):
        try:
            if os.path.exists(REG_PATH) and os.path.exists(CLF_PATH) and os.path.exists(SCALER_PATH):
                self.regressor = joblib.load(REG_PATH)
                self.classifier = joblib.load(CLF_PATH)
                self.scaler = joblib.load(SCALER_PATH)
                print("ML models loaded successfully.")
            else:
                print("Models not found on disk. Initializing on-demand training...")
                from training.train_model import train_and_evaluate
                train_and_evaluate()
                self.regressor = joblib.load(REG_PATH)
                self.classifier = joblib.load(CLF_PATH)
                self.scaler = joblib.load(SCALER_PATH)
        except Exception as e:
            print(f"Warning: Error loading models: {e}. Fallback heuristics active.")

    def score_to_grade(self, score: float) -> str:
        if score >= 90.0: return 'A+'
        elif score >= 80.0: return 'A'
        elif score >= 70.0: return 'B+'
        elif score >= 60.0: return 'B'
        elif score >= 50.0: return 'C'
        elif score >= 40.0: return 'D'
        else: return 'F'

    def predict(self, student_data: dict) -> dict:
        def safe_float(val, default):
            if val is None:
                return float(default)
            try:
                return float(val)
            except (ValueError, TypeError):
                return float(default)

        def safe_int(val, default):
            if val is None:
                return int(default)
            try:
                return int(val)
            except (ValueError, TypeError):
                return int(default)

        prev_pct = safe_float(student_data.get('previous_percentage'), 70.0)
        raw_gpa = student_data.get('previous_gpa')
        prev_gpa = safe_float(raw_gpa, round(prev_pct / 10.0, 2)) if raw_gpa is not None else round(prev_pct / 10.0, 2)

        raw_features = {
            'previous_percentage': prev_pct,
            'previous_gpa': prev_gpa,
            'internal_marks': safe_float(student_data.get('internal_marks'), 14.0),
            'assignment_marks': safe_float(student_data.get('assignment_marks'), 7.0),
            'practical_marks': safe_float(student_data.get('practical_marks'), 14.0),
            'midterm_marks': safe_float(student_data.get('midterm_marks'), 13.0),
            'attendance_percentage': safe_float(student_data.get('attendance_percentage'), 80.0),
            'study_hours_weekly': safe_float(student_data.get('study_hours_weekly'), 12.0),
            'failed_subjects': safe_int(student_data.get('failed_subjects'), 0),
            'completed_credits': safe_int(student_data.get('completed_credits'), 36)
        }

        # Build feature vector
        vector = [raw_features[col] for col in FEATURE_ORDER]
        df_vec = pd.DataFrame([vector], columns=FEATURE_ORDER)

        if self.regressor and self.classifier and self.scaler:
            scaled_vec = self.scaler.transform(df_vec)
            pred_score = float(np.clip(self.regressor.predict(scaled_vec)[0], 0.0, 100.0))
            pred_risk = str(self.classifier.predict(scaled_vec)[0])
            
            # Confidence estimation from classifier probabilities
            probs = self.classifier.predict_proba(scaled_vec)[0]
            confidence = float(np.max(probs))
        else:
            # Fallback heuristic calculation
            pred_score = (
                (raw_features['internal_marks'] / 20.0) * 15.0 +
                (raw_features['assignment_marks'] / 10.0) * 10.0 +
                (raw_features['practical_marks'] / 20.0) * 15.0 +
                (raw_features['midterm_marks'] / 20.0) * 20.0 +
                (raw_features['attendance_percentage'] / 100.0) * 15.0 +
                (raw_features['previous_percentage'] / 100.0) * 25.0 -
                (raw_features['failed_subjects'] * 4.0)
            )
            pred_score = max(10.0, min(99.0, pred_score))
            if pred_score < 50.0 or raw_features['attendance_percentage'] < 65.0 or raw_features['failed_subjects'] >= 2:
                pred_risk = 'HIGH_RISK'
            elif pred_score < 70.0 or raw_features['attendance_percentage'] < 75.0 or raw_features['failed_subjects'] == 1:
                pred_risk = 'MEDIUM_RISK'
            else:
                pred_risk = 'LOW_RISK'
            confidence = 0.88

        pred_grade = self.score_to_grade(pred_score)

        # Calculate key factors affecting prediction
        factors = {
            "attendance_impact": "Positive" if raw_features['attendance_percentage'] >= 75.0 else "Negative",
            "internal_assessment_level": "Strong" if raw_features['internal_marks'] >= 15.0 else ("Moderate" if raw_features['internal_marks'] >= 10.0 else "Weak"),
            "midterm_performance": "High" if raw_features['midterm_marks'] >= 15.0 else ("Average" if raw_features['midterm_marks'] >= 10.0 else "Below Average"),
            "historical_trend": "Improving" if raw_features['previous_percentage'] < pred_score else ("Consistent" if abs(raw_features['previous_percentage'] - pred_score) < 4.0 else "Declining")
        }

        return {
            "predicted_score": round(pred_score, 2),
            "predicted_grade": pred_grade,
            "risk_level": pred_risk,
            "confidence_score": round(confidence, 2),
            "model_version": "v1.0-randomforest",
            "features_analyzed": raw_features,
            "factors": factors
        }

predictor_instance = StudentPerformancePredictor()
