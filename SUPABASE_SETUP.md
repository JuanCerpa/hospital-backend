# 🗄️ Configuración de Supabase Storage

## 📋 Pasos para Configurar el Bucket y Políticas

### 1. Crear el Bucket para Imágenes

1. Ve a tu proyecto de Supabase: https://nrnmdzzbtihxfvyvpops.supabase.co
2. En el menú lateral, haz clic en **Storage**
3. Haz clic en **"Create a new bucket"** o **"New Bucket"**
4. Configura el bucket:
   - **Name**: `medicines-images`
   - **Public bucket**: ✅ **Activado** (importante para que las URLs sean públicas)
   - **File size limit**: 5 MB (opcional)
   - **Allowed MIME types**: `image/*` (opcional)
5. Haz clic en **"Create bucket"**

---

### 2. Configurar Políticas de Acceso (Policies)

Después de crear el bucket, necesitas configurar las políticas para permitir subir y leer imágenes.

#### Opción A: Políticas Públicas desde la UI (Más Simple) ✅ Recomendado

1. En **Storage** → selecciona el bucket `medicines-images`
2. Ve a la pestaña **"Policies"**
3. Haz clic en **"New Policy"**
4. Selecciona la plantilla: **"Allow public access"** (Esto crea todas las políticas automáticamente)
5. Click en **"Review"** y luego **"Save policy"**

**¡Listo!** Esto crea automáticamente las 4 políticas necesarias (INSERT, SELECT, UPDATE, DELETE).

---

#### Opción A (Alternativa): Crear Políticas Manualmente desde la UI

Si prefieres crear cada política por separado:

**Política 1: Permitir Subir Imágenes (INSERT)**

1. Click en **"New Policy"** → **"For full customization"** → **"Get started"**
2. Completa los campos:
   - **Policy name**: `Allow public uploads`
   - **Allowed operation**: Marca **INSERT** ✅
   - **Target roles**: `public`
   - **USING expression**: Déjalo vacío
   - **WITH CHECK expression**: Escribe:
     ```sql
     bucket_id = 'medicines-images'
     ```
3. Click **"Review"** → **"Save policy"**

**Política 2: Permitir Lectura Pública (SELECT)**

1. Click en **"New Policy"** → **"For full customization"** → **"Get started"**
2. Completa:
   - **Policy name**: `Allow public reads`
   - **Allowed operation**: Marca **SELECT** ✅
   - **Target roles**: `public`
   - **USING expression**: Escribe:
     ```sql
     bucket_id = 'medicines-images'
     ```
   - **WITH CHECK expression**: Déjalo vacío
3. Click **"Review"** → **"Save policy"**

**Política 3: Permitir Actualizar (UPDATE) - Opcional**

1. Click en **"New Policy"** → **"For full customization"** → **"Get started"**
2. Completa:
   - **Policy name**: `Allow public updates`
   - **Allowed operation**: Marca **UPDATE** ✅
   - **Target roles**: `public`
   - **USING expression**: Escribe:
     ```sql
     bucket_id = 'medicines-images'
     ```
   - **WITH CHECK expression**: Déjalo vacío
3. Click **"Review"** → **"Save policy"**

**Política 4: Permitir Eliminar (DELETE) - Opcional**

1. Click en **"New Policy"** → **"For full customization"** → **"Get started"**
2. Completa:
   - **Policy name**: `Allow public deletes`
   - **Allowed operation**: Marca **DELETE** ✅
   - **Target roles**: `public`
   - **USING expression**: Escribe:
     ```sql
     bucket_id = 'medicines-images'
     ```
   - **WITH CHECK expression**: Déjalo vacío
3. Click **"Review"** → **"Save policy"**

---

#### Opción B: Usar SQL Editor (Para usuarios avanzados)

Si prefieres usar SQL directamente, ve a **SQL Editor** en el menú lateral y ejecuta:

```sql
-- Política 1: Permitir Subir Imágenes
CREATE POLICY "Allow public uploads"
ON storage.objects
FOR INSERT
TO public
WITH CHECK (bucket_id = 'medicines-images');

-- Política 2: Permitir Lectura
CREATE POLICY "Allow public reads"
ON storage.objects
FOR SELECT
TO public
USING (bucket_id = 'medicines-images');

-- Política 3: Permitir Actualizar (Opcional)
CREATE POLICY "Allow public updates"
ON storage.objects
FOR UPDATE
TO public
USING (bucket_id = 'medicines-images');

-- Política 4: Permitir Eliminar (Opcional)
CREATE POLICY "Allow public deletes"
ON storage.objects
FOR DELETE
TO public
USING (bucket_id = 'medicines-images');
```

Ejecuta todo el bloque de una vez haciendo click en **"Run"**.

---

#### Opción C: Políticas con Autenticación (Más Seguro)

Si quieres que solo usuarios autenticados puedan subir imágenes:

**Política 1: Solo Usuarios Autenticados Pueden Subir**

```sql
CREATE POLICY "Authenticated users can upload"
ON storage.objects
FOR INSERT
TO authenticated
WITH CHECK (bucket_id = 'medicines-images');
```

**Política 2: Lectura Pública**

```sql
CREATE POLICY "Public can read images"
ON storage.objects
FOR SELECT
TO public
USING (bucket_id = 'medicines-images');
```

---

### 3. Configuración Rápida desde la UI

Si prefieres usar la interfaz gráfica:

1. Ve a **Storage** → `medicines-images` → **Policies**
2. Haz clic en **"New Policy"**
3. Selecciona una plantilla:
   - **"Allow public access"** → Para permitir acceso público total
   - **"Allow authenticated uploads only"** → Para restringir subidas

---

### 4. Verificar la Configuración

#### Desde el SQL Editor de Supabase:

```sql
-- Verificar que el bucket existe
SELECT * FROM storage.buckets WHERE name = 'medicines-images';

-- Verificar las políticas creadas
SELECT * FROM pg_policies WHERE tablename = 'objects';
```

#### Probar la Subida desde tu Backend:

```bash
curl -X POST "http://localhost:8080/api/upload/image" \
  -F "file=@/ruta/a/una/imagen.jpg"
```

Deberías recibir:

```json
{
  "success": true,
  "message": "Imagen subida exitosamente",
  "data": {
    "imageUrl": "https://nrnmdzzbtihxfvyvpops.supabase.co/storage/v1/object/public/medicines-images/abc123-uuid.jpg"
  }
}
```

---

## 🔧 Configuración del Backend (Ya está lista)

Tu archivo `application.properties` ya tiene las credenciales configuradas:

```properties
supabase.url=https://nrnmdzzbtihxfvyvpops.supabase.co
supabase.key=eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
supabase.bucket=medicines-images
```

---

## 🧪 Probar la Subida de Imágenes

### 1. Iniciar el Backend

```bash
cd c:\Users\usuario\Downloads\hospital\hospital
.\mvnw.cmd spring-boot:run
```

### 2. Subir una Imagen de Prueba

**Con cURL:**

```bash
curl -X POST "http://localhost:8080/api/upload/image" \
  -F "file=@C:\ruta\a\imagen.jpg"
```

**Con PowerShell:**

```powershell
$form = @{
    file = Get-Item "C:\ruta\a\imagen.jpg"
}
Invoke-RestMethod -Uri "http://localhost:8080/api/upload/image" -Method Post -Form $form
```

**Con Postman:**

1. Método: `POST`
2. URL: `http://localhost:8080/api/upload/image`
3. Body → form-data
4. Key: `file` (tipo: File)
5. Value: Selecciona una imagen
6. Send

### 3. Usar la URL en un Medicamento

```bash
curl -X POST "http://localhost:8080/api/medicines" \
  -H "Authorization: Bearer {TOKEN}" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Paracetamol",
    "genericName": "Acetaminofén",
    "stock": 100,
    "minStock": 10,
    "price": 5.50,
    "imageUrl": "https://nrnmdzzbtihxfvyvpops.supabase.co/storage/v1/object/public/medicines-images/abc123.jpg"
  }'
```

---

## 🛡️ Políticas Recomendadas para Producción

Para un entorno de producción, usa estas políticas más restrictivas:

```sql
-- 1. Solo backend puede subir (usando service_role key)
CREATE POLICY "Service role can upload"
ON storage.objects
FOR INSERT
TO service_role
WITH CHECK (bucket_id = 'medicines-images');

-- 2. Lectura pública para todos
CREATE POLICY "Public read access"
ON storage.objects
FOR SELECT
TO public
USING (bucket_id = 'medicines-images');

-- 3. Solo backend puede eliminar
CREATE POLICY "Service role can delete"
ON storage.objects
FOR DELETE
TO service_role
USING (bucket_id = 'medicines-images');
```

Luego, en tu backend, usa la **Service Role Key** (no la anon key) en producción:

```properties
# Para producción (más seguro)
supabase.key=${SUPABASE_SERVICE_ROLE_KEY}
```

La Service Role Key la encuentras en:
**Settings** → **API** → **Project API keys** → **service_role key**

---

## ❌ Solución a Errores Comunes

### Error: "new row violates row-level security policy"

**Causa**: No hay políticas configuradas o el bucket no es público.

**Solución**:
1. Ve a Storage → medicines-images → Policies
2. Crea las políticas mencionadas arriba
3. O activa "Public bucket" en la configuración del bucket

### Error: "Bucket not found"

**Causa**: El bucket no existe o el nombre está mal escrito.

**Solución**:
1. Verifica que el bucket se llame exactamente `medicines-images`
2. Verifica en `application.properties`: `supabase.bucket=medicines-images`

### Error: "Invalid API key"

**Causa**: La clave anon key es incorrecta.

**Solución**:
1. Ve a Settings → API → Project API keys
2. Copia la **anon key** correcta
3. Actualiza `application.properties`

---

## 📸 Ejemplo Completo de Flujo

### Frontend (JavaScript/TypeScript)

```typescript
// 1. Subir imagen
const uploadImage = async (file: File) => {
  const formData = new FormData();
  formData.append('file', file);
  
  const response = await fetch('http://localhost:8080/api/upload/image', {
    method: 'POST',
    body: formData
  });
  
  const result = await response.json();
  return result.data.imageUrl;
};

// 2. Crear medicamento con imagen
const createMedicine = async (medicineData, imageFile) => {
  // Primero subir imagen
  const imageUrl = await uploadImage(imageFile);
  
  // Luego crear medicamento
  const response = await fetch('http://localhost:8080/api/medicines', {
    method: 'POST',
    headers: {
      'Authorization': `Bearer ${token}`,
      'Content-Type': 'application/json'
    },
    body: JSON.stringify({
      ...medicineData,
      imageUrl: imageUrl
    })
  });
  
  return await response.json();
};
```

---

## ✅ Checklist de Configuración

- [ ] Crear bucket `medicines-images` en Supabase
- [ ] Marcar el bucket como **público**
- [ ] Crear política de INSERT (subida)
- [ ] Crear política de SELECT (lectura)
- [ ] Verificar credenciales en `application.properties`
- [ ] Probar subida con cURL o Postman
- [ ] Verificar que la URL retornada sea accesible
- [ ] Integrar con el frontend

---

## 🔗 Enlaces Útiles

- **Tu proyecto Supabase**: https://nrnmdzzbtihxfvyvpops.supabase.co
- **Documentación Storage**: https://supabase.com/docs/guides/storage
- **Documentación Policies**: https://supabase.com/docs/guides/storage/security/access-control

---

¡Listo! Ahora tu backend está configurado con tus credenciales de Supabase. Solo falta crear el bucket y las políticas en Supabase. 🚀
