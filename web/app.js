const $ = (s) => document.querySelector(s);

function renderInsight(i) {
  if (i.type === "stat")
    return `<p>${i.label}: <b>${i.percent}%</b></p><div class="bar"><div style="width:${i.percent}%"></div></div>`;
  return `<div class="action">▶ ${i.text}</div>`;
}

async function loadTrends() {
  const trends = await (await fetch("/api/trends")).json();
  $("#trends").innerHTML = trends.map(t => `
    <div class="card" data-id="${t.id}">
      <h3>${t.id}. ${t.title}</h3><p>${t.summary}</p>
      <div class="more" hidden>${t.insights.map(renderInsight).join("") || "<em>Details coming soon.</em>"}</div>
    </div>`).join("");
  document.querySelectorAll(".card").forEach(c =>
    c.addEventListener("click", () => { const m = c.querySelector(".more"); m.hidden = !m.hidden; }));
}

const questions = [
  ["collab", "Teams collaborate smoothly across functions"],
  ["shared", "Shared end-to-end outcome measures exist"],
  ["knowledge", "Workflows and AI lessons spread across the enterprise"],
  ["roles", "Human-AI collaboration roles are defined"],
];

$("#quiz").innerHTML = questions.map(([k, q]) =>
  `<label>${q}: <input type="range" min="0" max="5" value="2" id="q-${k}"></label>`).join("");

$("#go").addEventListener("click", async () => {
  const qs = new URLSearchParams(questions.map(([k]) => [k, $(`#q-${k}`).value]));
  const { score } = await (await fetch("/api/readiness?" + qs)).json();
  $("#result").textContent = `Readiness: ${score}/100`;
});

loadTrends();
