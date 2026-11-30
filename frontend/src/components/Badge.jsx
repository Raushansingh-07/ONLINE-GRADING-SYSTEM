import React from 'react';

export const GradeBadge = ({ grade }) => {
  const map = {
    'A+': 'bg-emerald-500/10 text-emerald-400 border-emerald-500/30',
    'A': 'bg-emerald-500/10 text-emerald-300 border-emerald-500/20',
    'B+': 'bg-blue-500/10 text-blue-400 border-blue-500/30',
    'B': 'bg-cyan-500/10 text-cyan-400 border-cyan-500/30',
    'C': 'bg-amber-500/10 text-amber-400 border-amber-500/30',
    'D': 'bg-orange-500/10 text-orange-400 border-orange-500/30',
    'F': 'bg-rose-500/10 text-rose-400 border-rose-500/30',
  };

  const style = map[grade] || 'bg-slate-200 text-slate-700 border-slate-300';

  return (
    <span className={`inline-flex items-center justify-center font-bold px-2.5 py-0.5 rounded-lg text-xs border font-mono ${style}`}>
      {grade || 'N/A'}
    </span>
  );
};

export const RiskBadge = ({ riskLevel }) => {
  if (riskLevel === 'HIGH_RISK') {
    return (
      <span className="inline-flex items-center gap-1.5 px-2.5 py-0.5 rounded-full text-xs font-semibold bg-rose-500/15 text-rose-400 border border-rose-500/30">
        <span className="h-1.5 w-1.5 rounded-full bg-rose-400 animate-ping" />
        High Risk
      </span>
    );
  }
  if (riskLevel === 'MEDIUM_RISK') {
    return (
      <span className="inline-flex items-center gap-1.5 px-2.5 py-0.5 rounded-full text-xs font-semibold bg-amber-500/15 text-amber-400 border border-amber-500/30">
        <span className="h-1.5 w-1.5 rounded-full bg-amber-400" />
        Moderate Risk
      </span>
    );
  }
  return (
    <span className="inline-flex items-center gap-1.5 px-2.5 py-0.5 rounded-full text-xs font-semibold bg-emerald-500/15 text-emerald-400 border border-emerald-500/30">
      <span className="h-1.5 w-1.5 rounded-full bg-emerald-400" />
      Low Risk
    </span>
  );
};
