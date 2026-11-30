"""
AI Recommendation Engine
Project: Automated Student Grading System Using DBMS, Machine Learning and AI
Generates personalized, data-driven academic advice based on student marks,
attendance, and predicted outcomes.
"""

from typing import List, Dict

class AIRecommendationEngine:
    @staticmethod
    def generate_recommendations(student_data: dict, prediction_result: dict) -> List[Dict]:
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

        recommendations = []
        
        att_pct = safe_float(student_data.get('attendance_percentage'), 80.0)
        internal = safe_float(student_data.get('internal_marks'), 14.0)
        midterm = safe_float(student_data.get('midterm_marks'), 14.0)
        practical = safe_float(student_data.get('practical_marks'), 14.0)
        assignment = safe_float(student_data.get('assignment_marks'), 7.0)
        failed_subs = safe_int(student_data.get('failed_subjects'), 0)
        risk_level = str(prediction_result.get('risk_level', 'LOW_RISK'))
        predicted_score = safe_float(prediction_result.get('predicted_score'), 75.0)
        subject_breakdowns = student_data.get('subject_breakdowns') or []

        # 1. Attendance Specific Recommendations
        if att_pct < 65.0:
            recommendations.append({
                "type": "ATTENDANCE",
                "priority": "HIGH",
                "text": f"CRITICAL: Current attendance is {att_pct:.1f}% (below mandatory 75% threshold). Immediate attendance recovery is required to prevent exam debarment.",
                "action": "Meet with your faculty advisor and attend all remaining lecture classes."
            })
        elif att_pct < 75.0:
            recommendations.append({
                "type": "ATTENDANCE",
                "priority": "MEDIUM",
                "text": f"Warning: Attendance is {att_pct:.1f}%. Increasing your attendance to 85%+ will directly improve your internal continuous assessment score.",
                "action": "Maintain consistent daily attendance for the next 4 weeks."
            })

        # 2. Subject Specific Weakness Detection
        if subject_breakdowns:
            for sub in subject_breakdowns:
                if isinstance(sub, dict):
                    sub_name = sub.get('subject_name', 'Subject')
                    sub_marks = safe_float(sub.get('total_marks'), 100.0)
                    sub_grade = str(sub.get('grade', 'C'))
                    
                    if sub_marks < 45.0 or sub_grade in ['F', 'D']:
                        recommendations.append({
                            "type": "SUBJECT_FOCUS",
                            "priority": "HIGH",
                            "text": f"Urgent focus needed in {sub_name} (Current Score: {sub_marks:.1f}/100, Grade: {sub_grade}). Practice core conceptual problems and review lecture recordings.",
                            "action": f"Dedicate 45 minutes daily to {sub_name} and attend weekly peer tutoring."
                        })
                    elif sub_marks < 65.0:
                        recommendations.append({
                            "type": "SUBJECT_FOCUS",
                            "priority": "MEDIUM",
                            "text": f"Moderate performance in {sub_name} ({sub_marks:.1f}/100). Solving past 3 years' university question papers will boost your grade to A/A+.",
                            "action": f"Solve two numerical problem sets per week in {sub_name}."
                        })
        elif internal < 11.0:
            recommendations.append({
                "type": "INTERNAL_MARKS",
                "priority": "HIGH",
                "text": f"Your average internal marks ({internal:.1f}/20) are below expected benchmark. Revise lecture notes before weekly quizzes.",
                "action": "Participate actively in classroom discussions and submit all mock assessments."
            })

        # 3. Practical / Lab Assessment Recommendations
        if practical < 12.0:
            recommendations.append({
                "type": "PRACTICAL",
                "priority": "HIGH",
                "text": f"Practical assessment score ({practical:.1f}/20) requires improvement. Spend more time in laboratory programming and debugging sessions.",
                "action": "Complete all pending lab experiments and execute verification test cases."
            })

        # 4. Midterm & Assignment Review
        if assignment < 6.0:
            recommendations.append({
                "type": "INTERNAL_MARKS",
                "priority": "MEDIUM",
                "text": f"Assignment submission score is {assignment:.1f}/10. Submitting thoroughly referenced assignments on time will provide easy score gains.",
                "action": "Submit all forthcoming assignments 24 hours prior to deadline."
            })

        # 5. High-Risk Emergency Action
        if risk_level == 'HIGH_RISK':
            recommendations.append({
                "type": "GENERAL_STUDY",
                "priority": "HIGH",
                "text": "Academic Risk Warning: Your cumulative scores indicate high probability of semester backlog. Structured revision plan initiated.",
                "action": "Schedule an academic counseling session with the HOD / Mentor this week."
            })

        # 6. Outstanding Performer Positive Reinforcement
        if predicted_score >= 88.0 and risk_level == 'LOW_RISK':
            recommendations.append({
                "type": "POSITIVE_REINFORCEMENT",
                "priority": "LOW",
                "text": f"Outstanding academic trajectory! Predicted final score is {predicted_score:.1f}% ({prediction_result.get('predicted_grade', 'A+')}). Keep up the exemplary consistency.",
                "action": "Explore competitive coding, open-source projects, or student research publications."
            })
        elif predicted_score >= 75.0 and len(recommendations) == 0:
            recommendations.append({
                "type": "POSITIVE_REINFORCEMENT",
                "priority": "LOW",
                "text": "Your performance is steady and above average. Maintain current study rhythm and aim for Distinction (80%+).",
                "action": "Continue regular revisions and practice previous semester question papers."
            })

        return recommendations
