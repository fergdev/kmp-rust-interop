// Loads r_print.wasm, decodes a C-string from memory, and exposes a function.

function readCString(ptr) {
  const mem = new Uint8Array(sideInstance.exports.memory.buffer);
  let end = ptr;
  while (mem[end] !== 0) end++;
  return new TextDecoder().decode(mem.subarray(ptr, end));
}

/** Call the side wasm and return a JS string */
export function getFromRust() {
  console.log("get from rust");
  const ptr = sideInstance.exports.print_from_rust();
  return readCString(ptr);
}

export let sideInstance = null;

export async function initSide() {
  // Prefer instantiateStreaming if your server serves application/wasm
  let result;
  try {
    result = await WebAssembly.instantiateStreaming(fetch("r_print.wasm"));
  } catch (e) {
    // Fallback if MIME type is wrong
    const resp = await fetch("r_print.wasm");
    const bytes = await resp.arrayBuffer();
    result = await WebAssembly.instantiate(bytes);
  }
  sideInstance = result.instance;
  console.log("loaded");
  console.log(sideInstance);
  console.log(readCString(sideInstance.exports.print_from_rust()));
  window.getFromRustSync = getFromRust;
  return sideInstance;
}
