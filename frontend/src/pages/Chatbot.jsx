import React, { useState } from "react";

const API_BASE = "http://localhost:9090";

function Chatbot() {
  const [input, setInput] = useState("");
  const [messages, setMessages] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const handleSend = async (e) => {
    e.preventDefault();
    if (!input.trim()) return;

    const userMessage = { role: "user", content: input };

    setMessages((prev) => [...prev, userMessage]);
    setLoading(true);
    setError("");

    try {
      const resp = await fetch(`${API_BASE}/api/chat`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ message: input }),
      });

      if (!resp.ok) {
        throw new Error("Erreur côté serveur");
      }

      const data = await resp.json();
      const botMessage = { role: "assistant", content: data.reply };

      setMessages((prev) => [...prev, botMessage]);
      setInput("");
    } catch (err) {
      console.error(err);
      setError("Impossible de contacter le chatbot.");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="page">
      <h1>Chatbot d'aide</h1>

      <div className="chat-container">
        <div className="chat-messages">
          {messages.map((m, idx) => (
            <div
              key={idx}
              className={
                m.role === "user" ? "chat-bubble user" : "chat-bubble bot"
              }
            >
              {m.content}
            </div>
          ))}
          {loading && <div className="chat-bubble bot">…</div>}
        </div>

        {error && <div className="alert alert-error">{error}</div>}

        <form className="chat-input" onSubmit={handleSend}>
          <input
            type="text"
            value={input}
            placeholder="Posez votre question…"
            onChange={(e) => setInput(e.target.value)}
          />
          <button type="submit" disabled={loading}>
            Envoyer
          </button>
        </form>
      </div>
    </div>
  );
}

export default Chatbot;
