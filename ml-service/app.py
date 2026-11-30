"""
FastAPI Microservice: AI/ML Student Performance & Recommendation API
Project: Automated Student Grading System Using DBMS, Machine Learning and AI
Port: 5001
"""

import os
import json
from typing import List, Optional, Dict, Any
from fastapi import FastAPI, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel, Field

from prediction.predictor import predictor_instance
from prediction.recommender import AIRecommendationEngine

app = FastAPI(
    title="Student Grading ML Microservice",
    description="Supervised Learning API for Academic Performance Prediction & Personalized Recommendations",
    version="1.0.0"
)

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

CURRENT_DIR = os.path.dirname(os.path.abspath(__file__))
METRICS_PATH = os.path.join(CURRENT_DIR, 'model', 'evaluation_metrics.json')

class SubjectScoreItem(BaseModel):
    subject_id: Optional[int] = None
    subject_name: Optional[str] = "Subject"
    total_marks: Optional[float] = 75.0
    grade: Optional[str] = "B"

class StudentPredictionRequest(BaseModel):
    student_id: Optional[int] = None
    student_name: Optional[str] = None
    roll_number: Optional[str] = None
    previous_percentage: float = Field(75.0, ge=0.0, le=100.0)
    previous_gpa: Optional[float] = Field(None, ge=0.0, le=10.0)
    internal_marks: float = Field(14.0, ge=0.0, le=20.0)
    assignment_marks: float = Field(7.0, ge=0.0, le=10.0)
    practical_marks: float = Field(14.0, ge=0.0, le=20.0)
    midterm_marks: float = Field(14.0, ge=0.0, le=20.0)
    attendance_percentage: float = Field(80.0, ge=0.0, le=100.0)
    study_hours_weekly: Optional[float] = Field(12.0, ge=0.0, le=60.0)
    failed_subjects: Optional[int] = Field(0, ge=0, le=10)
    completed_credits: Optional[int] = Field(36, ge=0, le=200)
    subject_breakdowns: Optional[List[SubjectScoreItem]] = []

@app.get("/health")
def health_check():
    return {
        "status": "UP",
        "service": "ML-Student-Grading-Predictor",
        "version": "1.0.0",
        "models_loaded": predictor_instance.regressor is not None and predictor_instance.classifier is not None,
        "engine": "Scikit-Learn (RandomForestRegressor + RandomForestClassifier)"
    }

@app.get("/metrics")
def get_evaluation_metrics():
    if os.path.exists(METRICS_PATH):
        with open(METRICS_PATH, 'r') as f:
            return json.load(f)
    else:
        # Train on demand if needed
        from training.train_model import train_and_evaluate
        metrics = train_and_evaluate()
        return metrics

@app.post("/predict")
def predict_student_performance(request: StudentPredictionRequest):
    try:
        data = request.model_dump()
        prediction = predictor_instance.predict(data)
        recommendations = AIRecommendationEngine.generate_recommendations(data, prediction)
        
        return {
            "success": True,
            "student_id": request.student_id,
            "student_name": request.student_name,
            "roll_number": request.roll_number,
            "prediction": prediction,
            "recommendations": recommendations,
            "timestamp": "2026-08-22T16:00:00"
        }
    except Exception as e:
        raise HTTPException(status_code=500, detail=f"Prediction error: {str(e)}")

@app.post("/batch-predict")
def batch_predict_students(requests: List[StudentPredictionRequest]):
    results = []
    for req in requests:
        data = req.model_dump()
        prediction = predictor_instance.predict(data)
        recommendations = AIRecommendationEngine.generate_recommendations(data, prediction)
        results.append({
            "student_id": req.student_id,
            "roll_number": req.roll_number,
            "prediction": prediction,
            "recommendations": recommendations
        })
    return {"success": True, "count": len(results), "predictions": results}

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=5001)
