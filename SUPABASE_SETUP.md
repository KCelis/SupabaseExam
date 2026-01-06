# Configuración de Supabase

## Paso 1: Crear proyecto en Supabase

1. Ve a https://supabase.com y crea una cuenta
2. Crea un nuevo proyecto
3. Copia la URL y la ANON KEY de tu proyecto

## Paso 1.5: **IMPORTANTE** - Deshabilitar confirmación de email

Para que el signup funcione sin confirmar email:

1. En tu proyecto de Supabase, ve a **Authentication** → **Providers** → **Email**
2. Desactiva la opción **"Confirm email"**
3. Guarda los cambios

Sin este paso, los usuarios no podrán iniciar sesión después de registrarse.

## Paso 2: Crear la tabla de tasks

Ejecuta este SQL en el SQL Editor de Supabase:

```sql
create table tasks (
  id uuid default gen_random_uuid() primary key,
  title text not null,
  description text not null default '',
  is_completed boolean default false,
  user_id uuid references auth.users not null,
  created_at timestamp with time zone default timezone('utc'::text, now()) not null
);

alter table tasks enable row level security;

create policy "Users can view their own tasks"
  on tasks for select
  using (auth.uid() = user_id);

create policy "Users can insert their own tasks"
  on tasks for insert
  with check (auth.uid() = user_id);

create policy "Users can update their own tasks"
  on tasks for update
  using (auth.uid() = user_id);

create policy "Users can delete their own tasks"
  on tasks for delete
  using (auth.uid() = user_id);
```

## Paso 3: Configurar credenciales

Edita el archivo:
`app/src/main/java/com/readychatai/supabaseexam/di/SupabaseModule.kt`

Reemplaza:
- `YOUR_SUPABASE_URL` con tu URL de Supabase
- `YOUR_SUPABASE_ANON_KEY` con tu ANON KEY de Supabase

## Paso 4: Solución temporal para compatibilidad

Debido a cambios en la API de Supabase Kotlin, necesitas usar la versión correcta.
Las dependencias ya están configuradas en el proyecto.

Si encuentras problemas de compilación, verifica que tu Android Studio esté actualizado
y ejecuta "Invalidate Caches / Restart".
