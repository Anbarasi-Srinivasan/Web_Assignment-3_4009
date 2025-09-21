import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class NumberServlet extends HttpServlet {
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Get the number from the request
        String numberStr = request.getParameter("number");
        int number = 0;
        
        try {
            number = Integer.parseInt(numberStr);
        } catch (NumberFormatException e) {
            displayError(out, "Please enter a valid number");
            return;
        }
        
        // Get the selected operations
        String[] operations = request.getParameterValues("operations");
        
        if (operations == null || operations.length == 0) {
            displayError(out, "Please select at least one operation");
            return;
        }
        
        // Display results with enhanced styling
        displayResults(out, number, operations);
    }
    
    private void displayError(PrintWriter out, String message) {
        out.println("<!DOCTYPE html>");
        out.println("<html><head>");
        out.println("<title>Error - Doraemon Number Magic</title>");
        out.println("<meta charset='UTF-8'>");
        out.println("<style>");
        out.println("body { font-family: 'Comic Sans MS', cursive; background: linear-gradient(135deg, #ff6b6b, #ffa726); ");
        out.println("min-height: 100vh; display: flex; align-items: center; justify-content: center; margin: 0; }");
        out.println(".error-container { background: white; padding: 40px; border-radius: 20px; text-align: center; ");
        out.println("box-shadow: 0 10px 30px rgba(0,0,0,0.3); max-width: 500px; }");
        out.println(".error-icon { font-size: 64px; margin-bottom: 20px; }");
        out.println("h1 { color: #ff6b6b; margin-bottom: 20px; }");
        out.println("p { color: #666; margin-bottom: 30px; font-size: 18px; }");
        out.println("a { background: linear-gradient(45deg, #6ebcff, #4CAF50); color: white; ");
        out.println("text-decoration: none; padding: 15px 30px; border-radius: 25px; ");
        out.println("font-weight: bold; transition: transform 0.3s; display: inline-block; }");
        out.println("a:hover { transform: scale(1.05); }");
        out.println("</style>");
        out.println("</head><body>");
        out.println("<div class='error-container'>");
        out.println("<div class='error-icon'>🤖💔</div>");
        out.println("<h1>Oops! Something went wrong!</h1>");
        out.println("<p>" + message + "</p>");
        out.println("<a href='javascript:history.back()'>🔙 Go Back</a>");
        out.println("</div>");
        out.println("</body></html>");
    }
    
    private void displayResults(PrintWriter out, int number, String[] operations) {
        out.println("<!DOCTYPE html>");
        out.println("<html><head>");
        out.println("<title>Results - Doraemon Number Magic</title>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<style>");
        
        // Enhanced CSS for results page
        out.println("* { box-sizing: border-box; margin: 0; padding: 0; font-family: 'Comic Sans MS', cursive; }");
        out.println("body { background: linear-gradient(135deg, #87CEEB 0%, #E0F6FF 50%, #98FB98 100%); ");
        out.println("min-height: 100vh; padding: 20px; animation: skyGradient 10s ease-in-out infinite; ");
        out.println("overflow-x: hidden; position: relative; }");
        
        out.println("@keyframes skyGradient {");
        out.println("0%, 100% { background: linear-gradient(135deg, #87CEEB 0%, #E0F6FF 50%, #98FB98 100%); }");
        out.println("50% { background: linear-gradient(135deg, #FFB6C1 0%, #FFF8DC 50%, #98FB98 100%); }");
        out.println("}");
        
        // Add floating clouds
        out.println(".cloud { position: fixed; background: white; border-radius: 50px; opacity: 0.8; ");
        out.println("animation: float-clouds 25s linear infinite; z-index: -1; }");
        out.println(".cloud:before, .cloud:after { content: ''; position: absolute; background: white; border-radius: 50px; }");
        out.println(".cloud1 { width: 80px; height: 30px; top: 15%; animation-delay: 0s; }");
        out.println(".cloud1:before { width: 50px; height: 50px; top: -25px; left: 10px; }");
        out.println(".cloud1:after { width: 60px; height: 40px; top: -15px; right: 10px; }");
        out.println(".cloud2 { width: 60px; height: 25px; top: 35%; animation-delay: -12s; }");
        out.println(".cloud2:before { width: 40px; height: 40px; top: -20px; left: 8px; }");
        out.println(".cloud2:after { width: 45px; height: 30px; top: -10px; right: 8px; }");
        out.println(".cloud3 { width: 100px; height: 35px; top: 65%; animation-delay: -18s; }");
        out.println(".cloud3:before { width: 60px; height: 60px; top: -30px; left: 15px; }");
        out.println(".cloud3:after { width: 70px; height: 45px; top: -20px; right: 15px; }");
        out.println("@keyframes float-clouds { 0% { transform: translateX(-120px); } 100% { transform: translateX(calc(100vw + 120px)); } }");
        
        // Add floating hearts
        out.println(".heart { position: fixed; color: #ff69b4; font-size: 25px; animation: float-hearts 15s ease-in-out infinite; z-index: -1; opacity: 0; }");
        out.println(".heart1 { top: 10%; left: 10%; animation-delay: 0s; }");
        out.println(".heart2 { top: 30%; right: 15%; animation-delay: -5s; }");
        out.println(".heart3 { top: 70%; left: 20%; animation-delay: -10s; }");
        out.println(".heart4 { top: 50%; right: 10%; animation-delay: -7.5s; }");
        out.println("@keyframes float-hearts { 0%, 20%, 80%, 100% { opacity: 0; transform: translateY(0) rotate(0deg) scale(0.5); } ");
        out.println("10%, 90% { opacity: 0.7; transform: translateY(-20px) rotate(15deg) scale(1); } ");
        out.println("50% { opacity: 1; transform: translateY(-40px) rotate(-15deg) scale(1.2); } }");
        
        // Add twinkling stars
        out.println(".star { position: fixed; color: #FFD700; font-size: 20px; animation: twinkle 3s ease-in-out infinite; z-index: -1; }");
        out.println(".star1 { top: 12%; left: 85%; animation-delay: 0s; }");
        out.println(".star2 { top: 25%; left: 8%; animation-delay: -1s; }");
        out.println(".star3 { top: 68%; right: 25%; animation-delay: -2s; }");
        out.println(".star4 { top: 82%; left: 75%; animation-delay: -1.5s; }");
        out.println(".star5 { top: 45%; left: 3%; animation-delay: -2.5s; }");
        out.println(".star6 { top: 60%; right: 5%; animation-delay: -0.5s; }");
        out.println("@keyframes twinkle { 0%, 100% { opacity: 0.3; transform: scale(0.8) rotate(0deg); } ");
        out.println("50% { opacity: 1; transform: scale(1.3) rotate(180deg); } }");
        
        // Add floating bubbles
        out.println(".bubble { position: fixed; border-radius: 50%; background: rgba(255, 255, 255, 0.3); ");
        out.println("animation: float-bubbles 20s linear infinite; z-index: -1; }");
        out.println(".bubble1 { width: 40px; height: 40px; left: 5%; animation-delay: 0s; }");
        out.println(".bubble2 { width: 25px; height: 25px; left: 25%; animation-delay: -5s; }");
        out.println(".bubble3 { width: 35px; height: 35px; left: 50%; animation-delay: -10s; }");
        out.println(".bubble4 { width: 30px; height: 30px; left: 75%; animation-delay: -15s; }");
        out.println(".bubble5 { width: 20px; height: 20px; left: 90%; animation-delay: -8s; }");
        out.println("@keyframes float-bubbles { 0% { transform: translateY(100vh) scale(0); opacity: 0; } ");
        out.println("10% { opacity: 1; } 90% { opacity: 1; } 100% { transform: translateY(-100px) scale(1); opacity: 0; } }");
        
        out.println(".container { max-width: 800px; margin: 0 auto; ");
        out.println("background: linear-gradient(145deg, rgba(255, 255, 255, 0.95), rgba(240, 248, 255, 0.95)); ");
        out.println("border-radius: 25px; padding: 40px; box-shadow: 0 15px 40px rgba(0, 0, 0, 0.2); ");
        out.println("backdrop-filter: blur(10px); border: 1px solid rgba(255, 255, 255, 0.3); ");
        out.println("animation: container-float 6s ease-in-out infinite; }");
        
        out.println("@keyframes container-float {");
        out.println("0%, 100% { transform: translateY(0) rotateY(0deg); }");
        out.println("33% { transform: translateY(-8px) rotateY(1deg); }");
        out.println("66% { transform: translateY(-12px) rotateY(-1deg); }");
        out.println("}");
        
        out.println(".header { text-align: center; margin-bottom: 40px; }");
        out.println(".header h1 { color: #0f4c81; font-size: 32px; margin-bottom: 10px; ");
        out.println("text-shadow: 3px 3px 0px #ffde59, -1px -1px 0px #ff69b4; ");
        out.println("animation: title-rainbow 3s ease-in-out infinite; }");
        
        out.println("@keyframes title-rainbow {");
        out.println("0%, 100% { color: #0f4c81; }");
        out.println("25% { color: #ff6b6b; }");
        out.println("50% { color: #4CAF50; }");
        out.println("75% { color: #9C27B0; }");
        out.println("}");
        
        out.println(".number-display { font-size: 24px; color: #ff6b6b; font-weight: bold; ");
        out.println("background: linear-gradient(45deg, #ff6b6b, #ffa726); -webkit-background-clip: text; ");
        out.println("-webkit-text-fill-color: transparent; background-clip: text; }");
        
        out.println(".results-grid { display: grid; gap: 20px; margin-bottom: 30px; }");
        out.println(".result-card { background: linear-gradient(145deg, white, #f8fdff); ");
        out.println("border-radius: 15px; padding: 25px; box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1); ");
        out.println("border-left: 5px solid #ff6b6b; position: relative; overflow: hidden; ");
        out.println("animation: card-appear 0.6s ease-out forwards; opacity: 0; transform: translateY(30px); }");
        
        out.println("@keyframes card-appear {");
        out.println("to { opacity: 1; transform: translateY(0); }");
        out.println("}");
        
        out.println(".result-card:nth-child(even) { border-left-color: #4CAF50; }");
        out.println(".result-card:nth-child(3n) { border-left-color: #9C27B0; }");
        out.println(".result-card:nth-child(4n) { border-left-color: #FF9800; }");
        out.println(".result-card:nth-child(5n) { border-left-color: #2196F3; }");
        
        out.println(".result-card::before { content: ''; position: absolute; top: 0; left: 0; ");
        out.println("width: 100%; height: 100%; background: linear-gradient(45deg, transparent 30%, ");
        out.println("rgba(255, 255, 255, 0.5) 50%, transparent 70%); transform: translateX(-100%); ");
        out.println("transition: transform 0.6s; }");
        out.println(".result-card:hover::before { transform: translateX(100%); }");
        
        out.println(".result-card h3 { color: #0f4c81; margin-bottom: 15px; font-size: 20px; ");
        out.println("display: flex; align-items: center; }");
        out.println(".result-card h3::before { margin-right: 10px; font-size: 24px; }");
        out.println(".result-card p { color: #555; line-height: 1.6; font-size: 16px; }");
        out.println(".result-value { font-weight: bold; color: #ff6b6b; font-size: 18px; }");
        
        // Add magical floating elements
        out.println(".magic-element { position: fixed; font-size: 30px; animation: magic-float 15s ease-in-out infinite; ");
        out.println("z-index: -1; opacity: 0.4; pointer-events: none; }");
        out.println(".magic1 { top: 20%; left: 15%; animation-delay: 0s; }");
        out.println(".magic2 { top: 40%; right: 10%; animation-delay: -3s; }");
        out.println(".magic3 { top: 65%; left: 8%; animation-delay: -6s; }");
        out.println(".magic4 { top: 80%; right: 20%; animation-delay: -9s; }");
        out.println(".magic5 { top: 55%; left: 85%; animation-delay: -12s; }");
        out.println("@keyframes magic-float { 0%, 100% { transform: translateY(0) rotate(0deg) scale(1); } ");
        out.println("25% { transform: translateY(-30px) rotate(90deg) scale(1.2); } ");
        out.println("50% { transform: translateY(-60px) rotate(180deg) scale(0.8); } ");
        out.println("75% { transform: translateY(-30px) rotate(270deg) scale(1.1); } }");
        
        // Add result card hover effects with particles
        out.println(".result-card:hover { transform: translateY(-10px) scale(1.02); ");
        out.println("box-shadow: 0 15px 35px rgba(0, 0, 0, 0.2); }");
        
        // Add confetti animation
        out.println(".confetti { position: fixed; width: 10px; height: 10px; z-index: 1000; ");
        out.println("animation: confetti-fall 3s linear infinite; }");
        out.println("@keyframes confetti-fall { 0% { transform: translateY(-100vh) rotate(0deg); opacity: 1; } ");
        out.println("100% { transform: translateY(100vh) rotate(720deg); opacity: 0; } }");
        
        // Add staggered animation delays
        for (int i = 1; i <= 5; i++) {
            out.println(".result-card:nth-child(" + i + ") { animation-delay: " + (i * 0.1) + "s; }");
        }
        
        out.println(".back-button { display: block; width: fit-content; margin: 30px auto 0; ");
        out.println("background: linear-gradient(45deg, #ff6b6b, #ff8e53, #ffd93d, #6bcf7f, #4d9de0, #9c88ff); ");
        out.println("background-size: 400% 400%; color: white; text-decoration: none; ");
        out.println("padding: 15px 30px; border-radius: 25px; font-weight: bold; ");
        out.println("animation: gradient-shift 3s ease infinite; transition: transform 0.3s; ");
        out.println("box-shadow: 0 4px 15px rgba(0, 0, 0, 0.2); text-transform: uppercase; letter-spacing: 1px; }");
        
        out.println("@keyframes gradient-shift {");
        out.println("0% { background-position: 0% 50%; }");
        out.println("50% { background-position: 100% 50%; }");
        out.println("100% { background-position: 0% 50%; }");
        out.println("}");
        
        out.println(".back-button:hover { transform: translateY(-3px) scale(1.05); ");
        out.println("box-shadow: 0 6px 20px rgba(0, 0, 0, 0.3); }");
        
        // Floating animations for background
        out.println(".float-emoji { position: fixed; font-size: 35px; animation: float-around 25s linear infinite; ");
        out.println("z-index: -1; opacity: 0.4; pointer-events: none; }");
        
        out.println("@keyframes float-around {");
        out.println("0% { transform: translateX(-100px) translateY(100vh) rotate(0deg); }");
        out.println("25% { transform: translateX(25vw) translateY(75vh) rotate(90deg); }");
        out.println("50% { transform: translateX(50vw) translateY(50vh) rotate(180deg); }");
        out.println("75% { transform: translateX(75vw) translateY(25vh) rotate(270deg); }");
        out.println("100% { transform: translateX(100vw) translateY(-100px) rotate(360deg); }");
        out.println("}");
        
        out.println("</style>");
        out.println("</head><body>");
        
        // Add animated background elements
        out.println("<div class='cloud cloud1'></div>");
        out.println("<div class='cloud cloud2'></div>");
        out.println("<div class='cloud cloud3'></div>");
        
        out.println("<div class='heart heart1'>💖</div>");
        out.println("<div class='heart heart2'>💕</div>");
        out.println("<div class='heart heart3'>💗</div>");
        out.println("<div class='heart heart4'>💝</div>");
        
        out.println("<div class='star star1'>⭐</div>");
        out.println("<div class='star star2'>✨</div>");
        out.println("<div class='star star3'>🌟</div>");
        out.println("<div class='star star4'>💫</div>");
        out.println("<div class='star star5'>⭐</div>");
        out.println("<div class='star star6'>🌟</div>");
        
        out.println("<div class='bubble bubble1'></div>");
        out.println("<div class='bubble bubble2'></div>");
        out.println("<div class='bubble bubble3'></div>");
        out.println("<div class='bubble bubble4'></div>");
        out.println("<div class='bubble bubble5'></div>");
        
        out.println("<div class='magic-element magic1'>🎯</div>");
        out.println("<div class='magic-element magic2'>🎪</div>");
        out.println("<div class='magic-element magic3'>🎨</div>");
        out.println("<div class='magic-element magic4'>🎭</div>");
        out.println("<div class='magic-element magic5'>🌈</div>");
        
        // Add floating background elements
        String[] floatingEmojis = {"🎯", "🌟", "💫", "🎪", "🎭", "🎨", "🌈", "⚡", "💝", "🎁"};
        for (int i = 0; i < floatingEmojis.length; i++) {
            out.println("<div class='float-emoji' style='animation-delay: -" + (i * 2.5) + "s; top: " + 
                       (Math.random() * 100) + "%; left: " + (Math.random() * 100) + "%;'>" + 
                       floatingEmojis[i] + "</div>");
        }
        
        out.println("<div class='container'>");
        out.println("<div class='header'>");
        out.println("<h1>🎊 Doraemon's Magical Results! 🎊</h1>");
        out.println("<p class='number-display'>For Number: " + number + "</p>");
        out.println("</div>");
        
        out.println("<div class='results-grid'>");
        
        // Process each operation
        for (String operation : operations) {
            out.println("<div class='result-card'>");
            
            try {
                switch(operation) {
                    case "factorial":
                        out.println("<h3>🧮 Factorial</h3>");
                        out.println("<p>The factorial of <span class='result-value'>" + number + 
                                   "</span> is: <span class='result-value'>" + 
                                   calculateFactorial(number) + "</span></p>");
                        break;
                        
                    case "palindrome":
                        out.println("<h3>🪞 Palindrome Check</h3>");
                        boolean isPalin = isPalindrome(number);
                        out.println("<p><span class='result-value'>" + number + "</span> is " + 
                                   (isPalin ? "<span class='result-value' style='color: #4CAF50;'>✅ a palindrome</span>" : 
                                   "<span class='result-value' style='color: #ff6b6b;'>❌ not a palindrome</span>") + 
                                   " number!</p>");
                        break;
                        
                    case "fibonacci":
                        out.println("<h3>🌀 Fibonacci Series</h3>");
                        out.println("<p>Fibonacci series up to <span class='result-value'>" + number + 
                                   "</span>:</p>");
                        out.println("<p style='margin-top: 10px; background: #f0f9ff; padding: 15px; " +
                                   "border-radius: 10px; font-family: monospace;'>" + 
                                   generateFibonacci(number) + "</p>");
                        break;
                        
                    case "prime":
                        out.println("<h3>💎 Prime Number Check</h3>");
                        boolean isPrimeNum = isPrime(number);
                        out.println("<p><span class='result-value'>" + number + "</span> is " + 
                                   (isPrimeNum ? "<span class='result-value' style='color: #4CAF50;'>💎 a prime</span>" : 
                                   "<span class='result-value' style='color: #ff6b6b;'>🔢 not a prime</span>") + 
                                   " number!</p>");
                        break;
                        
                    case "cubeRoot":
                        out.println("<h3>📐 Cube Root</h3>");
                        double cubeRoot = calculateCubeRoot(number);
                        out.println("<p>The cube root of <span class='result-value'>" + number + 
                                   "</span> is: <span class='result-value'>" + 
                                   String.format("%.3f", cubeRoot) + "</span></p>");
                        break;
                }
            } catch (Exception e) {
                out.println("<p style='color: #ff6b6b;'>❌ Error calculating " + operation + 
                           ": " + e.getMessage() + "</p>");
            }
            
            out.println("</div>");
        }
        
        out.println("</div>");
        
        out.println("<a href='javascript:history.back()' class='back-button'>🔙 Try Another Number</a>");
        out.println("</div>");
        
        // Add some JavaScript for additional effects
        out.println("<script>");
        
        // Create confetti effect
        out.println("function createConfetti() {");
        out.println("  const colors = ['#ff6b6b', '#4ecdc4', '#45b7d1', '#96ceb4', '#ffeaa7', '#dda0dd'];");
        out.println("  for(let i = 0; i < 50; i++) {");
        out.println("    setTimeout(() => {");
        out.println("      const confetti = document.createElement('div');");
        out.println("      confetti.className = 'confetti';");
        out.println("      confetti.style.left = Math.random() * 100 + 'vw';");
        out.println("      confetti.style.background = colors[Math.floor(Math.random() * colors.length)];");
        out.println("      confetti.style.animationDelay = Math.random() * 3 + 's';");
        out.println("      document.body.appendChild(confetti);");
        out.println("      setTimeout(() => confetti.remove(), 3000);");
        out.println("    }, i * 100);");
        out.println("  }");
        out.println("}");
        
        // Create floating sparkles
        out.println("function createSparkles() {");
        out.println("  setInterval(() => {");
        out.println("    const sparkle = document.createElement('div');");
        out.println("    sparkle.innerHTML = ['✨', '⭐', '🌟', '💫'][Math.floor(Math.random() * 4)];");
        out.println("    sparkle.style.position = 'fixed';");
        out.println("    sparkle.style.left = Math.random() * 100 + 'vw';");
        out.println("    sparkle.style.top = Math.random() * 100 + 'vh';");
        out.println("    sparkle.style.fontSize = Math.random() * 20 + 15 + 'px';");
        out.println("    sparkle.style.pointerEvents = 'none';");
        out.println("    sparkle.style.zIndex = '1000';");
        out.println("    sparkle.style.animation = 'sparkle-fade 3s ease-out forwards';");
        out.println("    document.body.appendChild(sparkle);");
        out.println("    setTimeout(() => sparkle.remove(), 3000);");
        out.println("  }, 1500);");
        out.println("}");
        
        // Add result card hover effects
        out.println("document.addEventListener('DOMContentLoaded', () => {");
        out.println("  createConfetti();");
        out.println("  createSparkles();");
        out.println("  ");
        out.println("  // Add hover particle effects to cards");
        out.println("  document.querySelectorAll('.result-card').forEach(card => {");
        out.println("    card.addEventListener('mouseenter', () => {");
        out.println("      for(let i = 0; i < 5; i++) {");
        out.println("        setTimeout(() => {");
        out.println("          const particle = document.createElement('div');");
        out.println("          particle.innerHTML = '✨';");
        out.println("          particle.style.position = 'absolute';");
        out.println("          particle.style.left = Math.random() * card.offsetWidth + 'px';");
        out.println("          particle.style.top = Math.random() * card.offsetHeight + 'px';");
        out.println("          particle.style.pointerEvents = 'none';");
        out.println("          particle.style.animation = 'sparkle-fade 1s ease-out forwards';");
        out.println("          card.appendChild(particle);");
        out.println("          setTimeout(() => particle.remove(), 1000);");
        out.println("        }, i * 100);");
        out.println("      }");
        out.println("    });");
        out.println("  });");
        out.println("});");
        
        out.println("// Add sparkle animation");
        out.println("const style = document.createElement('style');");
        out.println("style.textContent = `");
        out.println("  @keyframes sparkle-fade {");
        out.println("    0% { opacity: 0; transform: scale(0) rotate(0deg); }");
        out.println("    50% { opacity: 1; transform: scale(1.5) rotate(180deg); }");
        out.println("    100% { opacity: 0; transform: scale(0) rotate(360deg); }");
        out.println("  }`;");
        out.println("document.head.appendChild(style);");
        out.println("</script>");
        
        out.println("</body></html>");
    }
    
    // Factorial calculation
    private String calculateFactorial(int n) {
        if (n < 0) {
            return "Undefined for negative numbers";
        }
        if (n > 20) { // To prevent integer overflow
            return "Number too large for calculation (max 20)";
        }
        
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return String.format("%,d", result);
    }
    
    // Palindrome check
    private boolean isPalindrome(int n) {
        String numStr = Integer.toString(Math.abs(n)); // Use absolute value for negative numbers
        String reversed = new StringBuilder(numStr).reverse().toString();
        return numStr.equals(reversed);
    }
    
    // Fibonacci series generation
    private String generateFibonacci(int n) {
        if (n < 0) {
            return "Fibonacci requires non-negative number";
        }
        if (n == 0) return "0";
        
        StringBuilder series = new StringBuilder();
        long a = 0, b = 1;
        
        series.append(a);
        if (n >= 1) series.append(", ").append(b);
        
        for (int i = 2; i <= n && i < 50; i++) { // Limit to prevent overflow and excessive output
            long next = a + b;
            series.append(", ").append(next);
            a = b;
            b = next;
            
            // Prevent overflow
            if (next < 0) {
                series.append("... (overflow)");
                break;
            }
        }
        
        if (n > 50) {
            series.append("... (truncated for display)");
        }
        
        return series.toString();
    }
    
    // Prime number check
    private boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        
        // Check divisibility up to square root of n
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
    
    // Cube root calculation
    private double calculateCubeRoot(int n) {
        // Using Math.cbrt() for accurate cube root calculation
        return Math.cbrt(n);
    }
}