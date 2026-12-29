import type { Metadata } from "next";
import "./globals.css";

export const metadata: Metadata = {
  title: "AVRP engineering baseline",
  description: "Project foundation only; AVRP product workflows are not implemented.",
};

export default function RootLayout({ children }: Readonly<{ children: React.ReactNode }>) {
  return (
    <html lang="en">
      <body>{children}</body>
    </html>
  );
}
