/*************************************************
 * VARIABLES GENERALES
 *************************************************/
let listening = false;
let recognition;
let startTime = null;

const startBtn = document.getElementById("startBtn");
const statusText = document.getElementById("status");
const transcriptionDiv = document.getElementById("transcription");
const saveBtn = document.getElementById("saveBtn");
const fontSizeSelect = document.getElementById("fontSize");
const contrastBtn = document.getElementById("contrastBtn");
const nightBtn = document.getElementById("nightBtn");
const fileTypeSelect = document.getElementById("fileType");

/*************************************************
 * TRANSCRIPCIÓN EN TIEMPO REAL (RF01)
 *************************************************/
const SpeechRecognition =
  window.SpeechRecognition || window.webkitSpeechRecognition;

if (!SpeechRecognition) {
  alert("Este navegador no soporta reconocimiento de voz.");
} else {
  recognition = new SpeechRecognition();
  recognition.lang = "es-ES";
  recognition.continuous = true;
  recognition.interimResults = true;

  recognition.onstart = () => {
    statusText.textContent = "Estado: Escuchando";
  };

  recognition.onresult = (event) => {
    let textoFinal = "";

    for (let i = 0; i < event.results.length; i++) {
      textoFinal += event.results[i][0].transcript;
    }

    transcriptionDiv.textContent = textoFinal;
    statusText.textContent = "Estado: Mostrando texto";
  };

  recognition.onerror = (event) => {
    console.error("Error de reconocimiento:", event.error);
    statusText.textContent = "Estado: Error (" + event.error + ")";
  };

  recognition.onend = () => {
    if (listening) recognition.start();
  };
}

startBtn.addEventListener("click", () => {
  if (!listening) {
    listening = true;
    startTime = new Date();
    startBtn.textContent = "⏹ Detener Transcripción";
    recognition.start();
  } else {
    listening = false;
    recognition.stop();
    startBtn.textContent = "▶ Iniciar Transcripción";
    statusText.textContent = "Estado: Detenido";
  }
});

/*************************************************
 * ACCESIBILIDAD VISUAL (RF03)
 *************************************************/
fontSizeSelect.addEventListener("change", () => {
  transcriptionDiv.style.fontSize = fontSizeSelect.value;
});

contrastBtn.addEventListener("click", () => {
  transcriptionDiv.style.backgroundColor = "#000";
  transcriptionDiv.style.color = "#fff";
});

nightBtn.addEventListener("click", () => {
  transcriptionDiv.style.backgroundColor = "#212529";
  transcriptionDiv.style.color = "#f8f9fa";
});

/*************************************************
 * GUARDAR TRANSCRIPCIÓN (RF02)
 *************************************************/
saveBtn.addEventListener("click", () => {
  const text = transcriptionDiv.textContent.trim();

  if (!text) {
    alert("No hay texto para guardar.");
    return;
  }

  const tipo = fileTypeSelect.value;

  if (tipo === "txt") {
    saveTXT(text);
  } else if (tipo === "pdf") {
    savePDF(text);
  } else if (tipo === "docx") {
    saveDOCX(text);
  }
});

/*************************************************
 * FUNCIONES DE GUARDADO
 *************************************************/

// TXT
function saveTXT(text) {
  const blob = new Blob([text], { type: "text/plain" });
  download(blob, "transcripcion.txt");
}

// PDF
function savePDF(text) {
  const { jsPDF } = window.jspdf;
  const pdf = new jsPDF();

  pdf.setFontSize(12);
  const lineas = pdf.splitTextToSize(text, 180);
  pdf.text(lineas, 10, 10);

  pdf.save("transcripcion.pdf");
}

// DOCX (IMPLEMENTACIÓN MANUAL COMPATIBLE CON WORD)
function saveDOCX(text) {
  const contenido = `
  <html xmlns:o='urn:schemas-microsoft-com:office:office'
        xmlns:w='urn:schemas-microsoft-com:office:word'
        xmlns='http://www.w3.org/TR/REC-html40'>
  <head>
    <meta charset="utf-8">
    <title>Transcripción</title>
  </head>
  <body>
    <h2>Transcripción de Voz a Texto</h2>
    <p>${text.replace(/\n/g, "<br>")}</p>
  </body>
  </html>
  `;

  const blob = new Blob(["\ufeff", contenido], {
    type: "application/msword",
  });

  download(blob, "transcripcion.docx");
}

// DESCARGA GENÉRICA
function download(blob, filename) {
  const link = document.createElement("a");
  link.href = URL.createObjectURL(blob);
  link.download = filename;
  link.click();
}
