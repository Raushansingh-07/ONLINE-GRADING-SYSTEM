"""
Synthetic Academic Dataset Generator
Project: Automated Student Grading System Using DBMS, Machine Learning and AI
Note: This dataset is synthetically generated for academic modeling, training,
      and demonstrating supervised regression and classification workflows.
"""

import os
import numpy as np
import pandas as pd

def generate_student_dataset(n_samples: int = 1500, random_state: int = 42) -> pd.DataFrame:
    np.random.seed(random_state)
    
    # 1. Base study dedication and baseline ability (latent factor -2 to +2)
    latent_ability = np.random.normal(loc=0.0, scale=1.0, size=n_samples)
    
    # 2. Attendance percentage: correlated with latent ability (min 40%, max 100%)
    attendance = np.clip(75.0 + 12.0 * latent_ability + np.random.normal(0, 6.0, n_samples), 40.0, 100.0)
    
    # 3. Study hours weekly: correlated with ability (min 2 hrs, max 35 hrs)
    study_hours = np.clip(14.0 + 6.0 * latent_ability + np.random.normal(0, 3.5, n_samples), 2.0, 35.0)
    
    # 4. Previous percentage & GPA
    prev_percentage = np.clip(68.0 + 14.0 * latent_ability + np.random.normal(0, 5.0, n_samples), 35.0, 98.0)
    prev_gpa = np.clip(prev_percentage / 10.0 + np.random.normal(0, 0.2, n_samples), 3.5, 10.0)
    
    # 5. Continuous assessments (scaled to standard college marking schemes)
    # Internal: out of 20
    internal_marks = np.clip(13.0 + 3.5 * latent_ability + (attendance - 75) * 0.08 + np.random.normal(0, 1.5, n_samples), 4.0, 20.0)
    
    # Assignment: out of 10
    assignment_marks = np.clip(6.8 + 1.8 * latent_ability + (study_hours - 14) * 0.08 + np.random.normal(0, 0.8, n_samples), 2.0, 10.0)
    
    # Practical: out of 20
    practical_marks = np.clip(14.0 + 3.0 * latent_ability + (attendance - 75) * 0.06 + np.random.normal(0, 1.4, n_samples), 5.0, 20.0)
    
    # Midterm exam: out of 20
    midterm_marks = np.clip(12.5 + 3.8 * latent_ability + (study_hours - 14) * 0.12 + np.random.normal(0, 1.8, n_samples), 3.0, 20.0)
    
    # 6. Historical failed subjects (0 to 4)
    fail_prob = np.clip(0.35 - 0.25 * latent_ability, 0.01, 0.8)
    failed_subjects = np.random.binomial(n=3, p=fail_prob, size=n_samples)
    
    # 7. Completed credits
    completed_credits = np.random.choice([18, 36, 54, 72, 90], size=n_samples)
    
    # 8. True Final Exam Score (out of 100) combining all feature contributions + realistic noise
    # Weightings: 25% Internal/Practical, 20% Midterm, 15% Attendance, 25% Previous perf, 15% Study effort
    raw_final_score = (
        (internal_marks / 20.0) * 15.0 +
        (assignment_marks / 10.0) * 10.0 +
        (practical_marks / 20.0) * 15.0 +
        (midterm_marks / 20.0) * 20.0 +
        (attendance / 100.0) * 15.0 +
        (prev_percentage / 100.0) * 15.0 +
        (study_hours / 35.0) * 10.0 -
        (failed_subjects * 4.0) +
        np.random.normal(0, 2.5, n_samples)
    )
    final_score = np.clip(raw_final_score, 20.0, 99.5)
    
    # 9. Derive Grade from score
    def compute_grade(score):
        if score >= 90.0: return 'A+'
        elif score >= 80.0: return 'A'
        elif score >= 70.0: return 'B+'
        elif score >= 60.0: return 'B'
        elif score >= 50.0: return 'C'
        elif score >= 40.0: return 'D'
        else: return 'F'
        
    final_grade = [compute_grade(s) for s in final_score]
    
    # 10. Derive Risk Level based on predicted score, attendance, and failed subjects
    def compute_risk(score, att, fails):
        if score < 50.0 or att < 65.0 or fails >= 2:
            return 'HIGH_RISK'
        elif score < 68.0 or att < 75.0 or fails == 1:
            return 'MEDIUM_RISK'
        else:
            return 'LOW_RISK'
            
    risk_level = [compute_risk(s, a, f) for s, a, f in zip(final_score, attendance, failed_subjects)]
    
    df = pd.DataFrame({
        'student_id': range(1001, 1001 + n_samples),
        'previous_percentage': np.round(prev_percentage, 2),
        'previous_gpa': np.round(prev_gpa, 2),
        'internal_marks': np.round(internal_marks, 2),
        'assignment_marks': np.round(assignment_marks, 2),
        'practical_marks': np.round(practical_marks, 2),
        'midterm_marks': np.round(midterm_marks, 2),
        'attendance_percentage': np.round(attendance, 2),
        'study_hours_weekly': np.round(study_hours, 1),
        'failed_subjects': failed_subjects,
        'completed_credits': completed_credits,
        'final_score': np.round(final_score, 2),
        'final_grade': final_grade,
        'risk_level': risk_level
    })
    
    return df

if __name__ == '__main__':
    dataset_dir = os.path.dirname(os.path.abspath(__file__))
    output_path = os.path.join(dataset_dir, 'student_academic_dataset.csv')
    df = generate_student_dataset(n_samples=1500)
    df.to_csv(output_path, index=False)
    print(f"Generated {len(df)} synthetic student academic records saved to: {output_path}")
    print("\nDataset Summary Statistics:")
    print(df.describe())
    print("\nRisk Level Distribution:")
    print(df['risk_level'].value_counts())
    print("\nGrade Distribution:")
    print(df['final_grade'].value_counts())
