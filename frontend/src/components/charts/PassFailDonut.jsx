import React from 'react';
import { Chart as ChartJS, ArcElement, Tooltip, Legend } from 'chart.js';
import { Doughnut } from 'react-chartjs-2';

ChartJS.register(ArcElement, Tooltip, Legend);

const PassFailDonut = ({ passPercentage = 88, failPercentage = 12 }) => {
  const data = {
    labels: ['Passed', 'Failed'],
    datasets: [
      {
        data: [passPercentage, failPercentage],
        backgroundColor: ['rgba(16, 185, 129, 0.85)', 'rgba(239, 68, 68, 0.85)'],
        borderColor: ['#0f172a', '#0f172a'],
        borderWidth: 3,
        hoverOffset: 4,
      },
    ],
  };

  const options = {
    responsive: true,
    maintainAspectRatio: false,
    cutout: '72%',
    plugins: {
      legend: {
        position: 'bottom',
        labels: { color: '#94a3b8', boxWidth: 12, padding: 15 },
      },
      tooltip: {
        backgroundColor: '#0f172a',
        borderColor: '#334155',
        borderWidth: 1,
        titleColor: '#fff',
        bodyColor: '#cbd5e1',
        callbacks: {
          label: function (context) {
            return ` ${context.label}: ${context.raw}%`;
          },
        },
      },
    },
  };

  return (
    <div className="relative h-64 w-full flex items-center justify-center">
      <Doughnut data={data} options={options} />
      <div className="absolute top-1/2 left-1/2 -translate-x-1/2 -translate-y-1/2 text-center pointer-events-none pb-6">
        <span className="text-2xl font-black text-slate-900">{passPercentage}%</span>
        <p className="text-[10px] uppercase font-bold text-slate-500">Pass Rate</p>
      </div>
    </div>
  );
};

export default PassFailDonut;
