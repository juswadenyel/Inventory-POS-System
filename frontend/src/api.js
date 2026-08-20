const API = import.meta.env.VITE_API_URL || 'http://localhost:8080/api';
export async function api(path, options={}) { const r=await fetch(API+path,{headers:{'Content-Type':'application/json'},...options}); if(!r.ok) throw new Error((await r.json().catch(()=>({}))).message||'Request failed'); return r.status===204?null:r.json(); }
