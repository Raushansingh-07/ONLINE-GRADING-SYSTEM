import React from 'react';
import {
  Chart as ChartJS,
  CategoryScale,
  LinearScale,
  BarElement,
  Title,
  Tooltip,
  Legend
} from 'chart.js';
import { Bar } from 'react-chartjs-2';

ChartJS.register(CategoryScale, LinearScale, BarElement, Title, Tooltip, Legend);

const GradeDistributionBar = ({ distribution }) => {
  const labels = ['A+', 'A', 'B+', 'B', 'C', 'D', 'F'];
  const dataValues = labels.map((l) => (distribution && distribution[l] ? distribution[l] : 0));

  const data = {
    labels,
    datasets: [
      {
        label: 'Student Count',
        data: dataValues,
        backgroundColor: [
          'rgba(16, 185, 129, 0.8)', // A+ Emerald
          'rgba(52, 211, 153, 0.8)', // A Light Emerald
          'rgba(99, 102, 241, 0.8)', // B+ Indigo
          'rgba(59, 130, 246, 0.8)', // B Blue
          'rgba(245, 158, 11, 0.8)', // C Amber
          'rgba(249, 115, 22, 0.8)', // D Orange
          'rgba(239, 68, 68, 0.8)',  // F Rose
        ],
        borderRadius: 8,
        borderWidth: 1,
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
        padding: 10,
        displayColors: false,
      },
    },
    scales: {
      x: {
        grid: { color: 'rgba(51, 65, 85, 0.3)' },
        ticks: { color: '#94a3b8', font: { weight: '600' } },
      },
      y: {
        grid: { color: 'rgba(51, 65, 85, 0.3)' },
        ticks: { color: '#94a3b8', stepSize: 1 },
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

export default GradeDistributionBar;
