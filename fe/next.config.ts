import type { NextConfig } from "next";
import path from "path";

const nextConfig: NextConfig = {
  reactCompiler: true,
  turbopack: {
    // Force app directory as root (avoids parent git/lockfile misdetect)
    root: path.resolve(__dirname),
  },
};

export default nextConfig;
