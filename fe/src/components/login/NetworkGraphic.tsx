export default function NetworkGraphic() {
  const nodes = [
    { cx: 120, cy: 130, r: 28, fill: "#800000", icon: true },
    { cx: 48, cy: 48, r: 18, fill: "#FDF2B3" },
    { cx: 200, cy: 42, r: 16, fill: "#C45C5C" },
    { cx: 230, cy: 160, r: 20, fill: "#FDF2B3" },
    { cx: 40, cy: 200, r: 14, fill: "#A63D3D" },
    { cx: 160, cy: 230, r: 16, fill: "#E8C9C9" },
    { cx: 90, cy: 280, r: 12, fill: "#FDF2B3" },
  ];

  const edges: [number, number][] = [
    [0, 1],
    [0, 2],
    [0, 3],
    [0, 4],
    [0, 5],
    [1, 4],
    [3, 5],
    [5, 6],
  ];

  return (
    <svg
      viewBox="0 0 260 310"
      className="w-full h-full"
      aria-hidden="true"
    >
      {edges.map(([a, b], i) => (
        <line
          key={i}
          x1={nodes[a].cx}
          y1={nodes[a].cy}
          x2={nodes[b].cx}
          y2={nodes[b].cy}
          stroke="#C9A8A8"
          strokeWidth="1.5"
          strokeOpacity="0.7"
        />
      ))}
      {nodes.map((n, i) => (
        <g key={i}>
          <circle
            cx={n.cx}
            cy={n.cy}
            r={n.r}
            fill={n.fill}
            stroke="#fff"
            strokeWidth="3"
          />
          {n.icon && (
            <g transform={`translate(${n.cx - 12}, ${n.cy - 12})`}>
              <circle cx="12" cy="9" r="5" fill="#FDF2B3" />
              <path
                d="M3 21c0-5 4-8 9-8s9 3 9 8"
                fill="none"
                stroke="#FDF2B3"
                strokeWidth="2"
                strokeLinecap="round"
              />
            </g>
          )}
          {!n.icon && n.fill !== "#FDF2B3" && (
            <>
              <circle cx={n.cx} cy={n.cy - 3} r={n.r * 0.28} fill="#fff" opacity="0.85" />
              <ellipse
                cx={n.cx}
                cy={n.cy + n.r * 0.35}
                rx={n.r * 0.45}
                ry={n.r * 0.28}
                fill="#fff"
                opacity="0.85"
              />
            </>
          )}
          {!n.icon && n.fill === "#FDF2B3" && (
            <>
              <circle cx={n.cx} cy={n.cy - 3} r={n.r * 0.28} fill="#800000" opacity="0.55" />
              <ellipse
                cx={n.cx}
                cy={n.cy + n.r * 0.35}
                rx={n.r * 0.45}
                ry={n.r * 0.28}
                fill="#800000"
                opacity="0.55"
              />
            </>
          )}
        </g>
      ))}
    </svg>
  );
}
