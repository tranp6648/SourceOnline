export default function ChartsGraphic() {
  const bars = [
    { x: 20, h: 70, fill: "#E8A0A0" },
    { x: 52, h: 110, fill: "#C45C5C" },
    { x: 84, h: 55, fill: "#F0C4C4" },
    { x: 116, h: 95, fill: "#A63D3D" },
    { x: 148, h: 130, fill: "#800000" },
    { x: 180, h: 80, fill: "#C45C5C" },
  ];

  const linePoints = [
    [36, 150],
    [68, 95],
    [100, 130],
    [132, 85],
    [164, 50],
    [196, 90],
  ];

  const linePath = linePoints
    .map(([x, y], i) => `${i === 0 ? "M" : "L"}${x} ${y}`)
    .join(" ");

  return (
    <svg
      viewBox="0 0 240 320"
      className="w-full h-full"
      aria-hidden="true"
    >
      {/* Funnel */}
      <g transform="translate(40, 10)">
        <path
          d="M10 8 H150 L120 48 H40 Z"
          fill="#800000"
          opacity="0.9"
        />
        <path
          d="M40 56 H120 L105 88 H55 Z"
          fill="#C45C5C"
          opacity="0.85"
        />
        <path
          d="M55 96 H105 L95 120 H65 Z"
          fill="#E8A0A0"
          opacity="0.9"
        />
        <path
          d="M70 128 H90 L85 148 H75 Z"
          fill="#FDF2B3"
        />
      </g>

      {/* Chart area */}
      <g transform="translate(10, 170)">
        <line
          x1="10"
          y1="140"
          x2="210"
          y2="140"
          stroke="#D4C9C0"
          strokeWidth="1.5"
        />
        {bars.map((b, i) => (
          <rect
            key={i}
            x={b.x}
            y={140 - b.h}
            width="22"
            height={b.h}
            rx="4"
            fill={b.fill}
            opacity="0.85"
          />
        ))}
        <path
          d={linePath}
          fill="none"
          stroke="#5C1A1A"
          strokeWidth="2.5"
          strokeLinecap="round"
          strokeLinejoin="round"
        />
        {linePoints.map(([x, y], i) => (
          <circle
            key={i}
            cx={x}
            cy={y}
            r="5"
            fill="#FDF2B3"
            stroke="#800000"
            strokeWidth="2"
          />
        ))}
      </g>
    </svg>
  );
}
