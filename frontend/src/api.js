const BASE='http://localhost:8080/api';
export async function api(path,options={}) {
 const res=await fetch(BASE+path,{...options,headers:{...(options.body instanceof FormData?{}:{'Content-Type':'application/json'}),...(options.headers||{})}});
 const data=res.status===204?null:await res.json().catch(()=>({error:'Unexpected server response'}));
 if(!res.ok) throw new Error(data?.error||`Request failed (${res.status})`); return data;
}
