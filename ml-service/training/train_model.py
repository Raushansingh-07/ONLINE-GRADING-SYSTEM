"""
ML Model Training & Evaluation Pipeline
Project: Automated Student Grading System Using DBMS, Machine Learning and AI
Algorithms:
  1. Random Forest Regressor (Target: final_score)
  2. Random Forest Classifier (Target: risk_level: LOW_RISK, MEDIUM_RISK, HIGH_RISK)
Metrics: MAE, RMSE, R2, Accuracy, Precision, Recall, F1-Score
"""

import os
import json
import numpy as np
import pandas as pd
import joblib
from sklearn.model_selection import train_test_split
from sklearn.preprocessing import StandardScaler
from sklearn.ensemble import RandomForestRegressor, RandomForestClassifier
from sklearn.linear_model import LinearRegression, LogisticRegression
from sklearn.metrics import (
    mean_absolute_error, mean_squared_error, r2_score,
    accuracy_score, precision_score, recall_score, f1_score, confusion_matrix
)

# Define paths
CURRENT_DIR = os.path.dirname(os.path.abspath(__file__))
BASE_DIR = os.path.abspath(os.path.join(CURRENT_DIR, '..'))
DATASET_PATH = os.path.join(BASE_DIR, 'dataset', 'student_academic_dataset.csv')
MODEL_DIR = os.path.join(BASE_DIR, 'model')
os.makedirs(MODEL_DIR, exist_ok=True)

# Ensure dataset exists
if not os.path.exists(DATASET_PATH):
    import sys
    sys.path.append(os.path.join(BASE_DIR, 'dataset'))
    from generate_synthetic_dataset import generate_student_dataset
    df = generate_student_dataset(n_samples=1500)
    df.to_csv(DATASET_PATH, index=False)
    print(f"Generated dataset with {len(df)} rows.")

def train_and_evaluate():
    print("Loading academic dataset...")
    df = pd.read_csv(DATASET_PATH)
    
    # 1. Feature Definition
    FEATURE_COLS = [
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
    
    X = df[FEATURE_COLS]
    y_reg = df['final_score']
    y_clf = df['risk_level']
    
    # 2. Train-Test Split (80% Train, 20% Test)
    X_train, X_test, y_train_reg, y_test_reg, y_train_clf, y_test_clf = train_test_split(
        X, y_reg, y_clf, test_size=0.20, random_state=42, stratify=y_clf
    )
    
    # 3. Feature Scaling
    scaler = StandardScaler()
    X_train_scaled = scaler.fit_transform(X_train)
    X_test_scaled = scaler.transform(X_test)
    
    # 4. Train Regression Model (Random Forest Regressor + Baseline Linear Regression)
    print("Training Supervised Models...")
    lin_reg = LinearRegression()
    lin_reg.fit(X_train_scaled, y_train_reg)
    lin_preds = lin_reg.predict(X_test_scaled)
    
    rf_reg = RandomForestRegressor(n_estimators=120, max_depth=12, random_state=42)
    rf_reg.fit(X_train_scaled, y_train_reg)
    rf_reg_preds = rf_reg.predict(X_test_scaled)
    
    # Regression Metrics
    mae = mean_absolute_error(y_test_reg, rf_reg_preds)
    rmse = np.sqrt(mean_squared_error(y_test_reg, rf_reg_preds))
    r2 = r2_score(y_test_reg, rf_reg_preds)
    
    # 5. Train Classification Model (Random Forest Classifier for Risk Level)
    rf_clf = RandomForestClassifier(n_estimators=100, max_depth=10, random_state=42)
    rf_clf.fit(X_train_scaled, y_train_clf)
    clf_preds = rf_clf.predict(X_test_scaled)
    
    # Classification Metrics
    accuracy = accuracy_score(y_test_clf, clf_preds)
    precision = precision_score(y_test_clf, clf_preds, average='weighted')
    recall = recall_score(y_test_clf, clf_preds, average='weighted')
    f1 = f1_score(y_test_clf, clf_preds, average='weighted')
    
    # Feature Importance for Explainability
    importances = dict(zip(FEATURE_COLS, [round(float(val), 4) for val in rf_reg.feature_importances_]))
    
    metrics = {
        "model_metadata": {
            "regressor_algorithm": "RandomForestRegressor (n_estimators=120, max_depth=12)",
            "classifier_algorithm": "RandomForestClassifier (n_estimators=100, max_depth=10)",
            "training_samples": len(X_train),
            "testing_samples": len(X_test),
            "features_used": FEATURE_COLS
        },
        "regression_metrics": {
            "MAE": round(float(mae), 4),
            "RMSE": round(float(rmse), 4),
            "R2_Score": round(float(r2), 4),
            "Baseline_Linear_R2": round(float(r2_score(y_test_reg, lin_preds)), 4)
        },
        "classification_metrics": {
            "Accuracy": round(float(accuracy), 4),
            "Precision": round(float(precision), 4),
            "Recall": round(float(recall), 4),
            "F1_Score": round(float(f1), 4)
        },
        "feature_importances": importances
    }
    
    # 6. Save Trained Artifacts
    reg_model_path = os.path.join(MODEL_DIR, 'performance_regressor.joblib')
    clf_model_path = os.path.join(MODEL_DIR, 'risk_classifier.joblib')
    scaler_path = os.path.join(MODEL_DIR, 'feature_scaler.joblib')
    metrics_path = os.path.join(MODEL_DIR, 'evaluation_metrics.json')
    
    joblib.dump(rf_reg, reg_model_path)
    joblib.dump(rf_clf, clf_model_path)
    joblib.dump(scaler, scaler_path)
    
    with open(metrics_path, 'w') as f:
        json.dump(metrics, f, indent=4)
        
    print("\n========== MODEL EVALUATION SUMMARY ==========")
    print(f"Regression MAE:  {mae:.4f} marks")
    print(f"Regression RMSE: {rmse:.4f} marks")
    print(f"Regression R2:   {r2:.4f} (Baseline: {r2_score(y_test_reg, lin_preds):.4f})")
    print(f"Risk Classifier Accuracy: {accuracy*100:.2f}%")
    print(f"Risk Classifier F1-Score: {f1:.4f}")
    print("\nFeature Importances:")
    for feat, imp in sorted(importances.items(), key=lambda x: x[1], reverse=True):
        print(f"  - {feat}: {imp*100:.2f}%")
    print(f"\nModel artifacts successfully saved in {MODEL_DIR}")
    
    return metrics

if __name__ == '__main__':
    train_and_evaluate()
