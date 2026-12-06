"use client";

import { useState, FormEvent } from "react";
import { Eye, EyeOff, ArrowRight } from "lucide-react";
import Link from "next/link";

export default function LoginForm() {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [showPassword, setShowPassword] = useState(false);
  const [remember, setRemember] = useState(false);

  function handleSubmit(e: FormEvent) {
    e.preventDefault();
    // Hook up auth later — UI only for now
  }

  return (
    <form
      onSubmit={handleSubmit}
      className="relative z-10 w-full max-w-[420px] bg-white rounded-[28px] shadow-[0_20px_60px_rgba(80,40,40,0.12)] px-8 py-10 sm:px-10 sm:py-11"
    >
      <div className="mb-8 text-center">
        <h1
          className="text-[28px] sm:text-[32px] font-bold text-[#800000] tracking-tight leading-tight"
          style={{ fontFamily: "var(--font-login-display), Georgia, serif" }}
        >
          Welcome back!
        </h1>
        <p className="mt-2 text-sm text-[#8A7F76]">
          Sign in to continue your CRM course
        </p>
      </div>

      <div className="space-y-5">
        <div>
          <label
            htmlFor="login-email"
            className="block text-[13px] font-semibold text-[#2D2A26] mb-2"
          >
            Email or Phone Number
          </label>
          <input
            id="login-email"
            type="text"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            placeholder="example@serene.vn"
            autoComplete="username"
            className="w-full h-12 px-4 rounded-xl border border-[#E8E2D9] bg-white text-[15px] text-[#2D2A26] placeholder:text-[#B5ADA3] outline-none transition-shadow focus:border-[#800000]/40 focus:ring-2 focus:ring-[#800000]/15"
          />
        </div>

        <div>
          <label
            htmlFor="login-password"
            className="block text-[13px] font-semibold text-[#2D2A26] mb-2"
          >
            Password
          </label>
          <div className="relative">
            <input
              id="login-password"
              type={showPassword ? "text" : "password"}
              value={password}
              onChange={(e) => setPassword(e.target.value)}
              placeholder="••••••••"
              autoComplete="current-password"
              className="w-full h-12 px-4 pr-12 rounded-xl border border-[#E8E2D9] bg-white text-[15px] text-[#2D2A26] placeholder:text-[#B5ADA3] outline-none transition-shadow focus:border-[#800000]/40 focus:ring-2 focus:ring-[#800000]/15"
            />
            <button
              type="button"
              onClick={() => setShowPassword((v) => !v)}
              className="absolute right-3 top-1/2 -translate-y-1/2 p-1.5 text-[#A89F94] hover:text-[#800000] transition-colors"
              aria-label={showPassword ? "Hide password" : "Show password"}
            >
              {showPassword ? <EyeOff size={18} /> : <Eye size={18} />}
            </button>
          </div>
        </div>

        <div className="flex items-center justify-between pt-0.5">
          <label className="flex items-center gap-2 cursor-pointer select-none">
            <input
              type="checkbox"
              checked={remember}
              onChange={(e) => setRemember(e.target.checked)}
              className="peer sr-only"
            />
            <span
              className={`flex h-[18px] w-[18px] items-center justify-center rounded-[4px] border transition-colors ${
                remember
                  ? "bg-[#800000] border-[#800000]"
                  : "bg-white border-[#D4CCC2]"
              }`}
            >
              {remember && (
                <svg width="10" height="8" viewBox="0 0 10 8" fill="none">
                  <path
                    d="M1 4L3.5 6.5L9 1"
                    stroke="white"
                    strokeWidth="1.8"
                    strokeLinecap="round"
                    strokeLinejoin="round"
                  />
                </svg>
              )}
            </span>
            <span className="text-[13px] text-[#5C554E]">Remember me</span>
          </label>

          <Link
            href="#"
            className="text-[13px] font-medium text-[#800000] hover:underline underline-offset-2"
          >
            Forgot password?
          </Link>
        </div>

        <button
          type="submit"
          className="group mt-2 w-full h-12 rounded-xl bg-[#800000] text-white text-[15px] font-semibold flex items-center justify-center gap-2 shadow-[0_8px_20px_rgba(128,0,0,0.25)] hover:bg-[#6B0000] active:scale-[0.99] transition-all"
        >
          Sign In
          <ArrowRight
            size={18}
            className="transition-transform group-hover:translate-x-0.5"
          />
        </button>
      </div>

      <p className="mt-7 text-center text-[13px] text-[#8A7F76]">
        Don&apos;t have an account?{" "}
        <Link
          href="#"
          className="font-semibold text-[#800000] hover:underline underline-offset-2"
        >
          Sign up now
        </Link>
      </p>
    </form>
  );
}
