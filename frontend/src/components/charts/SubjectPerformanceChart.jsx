import React from 'react';
import {
  Chart as ChartJS,
  CategoryScale,
  LinearScale,
  BarElement,
  Title,
  Tooltip,
  Legend,
} from 'chart.js';
import { Bar } from 'react-chartjs-2';

ChartJS.register(CategoryScale, LinearScale, BarElement, Title, Tooltip, Legend);

const SubjectPerformanceChart = ({ marks = [] }) => {
  const labels = marks.map((m) => m.subjectCode || m.subjectName?.substring(0, 10) || 'Sub');
  const scoredData = marks.map((m) => (m.totalMarks ? parseFloat(m.totalMarks) : 0));

  const data = {
    labels,
    datasets: [
      {
        label: 'Marks Obtained (out of 100)',
        data: scoredData,
        backgroundColor: scoredData.map((v) =>
          v >= 75 ? 'rgba(16, 185, 129, 0.8)' : v >= 50 ? 'rgba(99, 102, 241, 0.8)' : 'rgba(239, 68, 68, 0.8)'
        ),
        borderRadius: 8,
      },
    ],
  };

  const options = {
    responsive: true,
    maintainAspectRatio: false,
    plugins: {
      legend: { display: false },
      tooltip: {
        backgroundColor: '#0f172a',
        borderColor: '#334155',
        borderWidth: 1,
        titleColor: '#fff',
        bodyColor: '#cbd5e1',
        callbacks: {
          afterLabel: function (context) {
            const idx = context.dataIndex;
            const markObj = marks[idx];
            return markObj ? `Grade: ${markObj.grade} (GP: ${markObj.gradePoint})` : '';
          },
        },
      },
    },
    scales: {
      x: {
        grid: { color: 'rgba(51, 65, 85, 0.3)' },
        ticks: { color: '#94a3b8', font: { weight: '600' } },
      },
      y: {
        grid: { color: 'rgba(51, 65, 85, 0.3)' },
        ticks: { color: '#94a3b8' },
        max: 100,
        beginAtZero: true,
      },
    },
  };

  return (
    <div className="h-64 w-full">
      <Bar data={data} options={options} />
    </div>
  );
};

export default SubjectPerformanceChart;
