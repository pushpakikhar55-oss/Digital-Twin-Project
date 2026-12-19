/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{js,jsx}",
  ],
  theme: {
    extend: {
      colors: {
        // Matches the FactoryOS/SETU prototype's brand palette
        amber: '#F2A93B',
        steel: '#3E5C76',
        teal: '#4FB6A9',
      },
    },
  },
  plugins: [],
}
