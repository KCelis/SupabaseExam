# Todo App con Supabase

Aplicación de tareas (TODO) para Android desarrollada con Jetpack Compose, Clean Architecture, Dagger Hilt y Supabase.

## 🏗️ Tecnologías

- **Jetpack Compose** - UI moderna y declarativa
- **Clean Architecture** - Separación de capas (Data, Domain, Presentation)
- **Dagger Hilt** - Inyección de dependencias
- **KSP** - Procesamiento de anotaciones
- **Supabase** - Backend as a Service (Auth + Database)
- **Kotlin Coroutines** - Programación asíncrona
- **Material 3** - Diseño moderno

## 🚀 Configuración del Proyecto

### 1. Clonar el repositorio

```bash
git clone <tu-repo-url>
cd SupabaseExam
```

### 2. Configurar Supabase

#### a) Crear proyecto en Supabase
1. Ve a [https://supabase.com](https://supabase.com)
2. Crea una cuenta y un nuevo proyecto
3. Copia tu **Project URL** y **anon/public key**

#### b) Deshabilitar confirmación de email (opcional, para desarrollo)
1. En tu proyecto de Supabase: **Authentication** → **Providers** → **Email**
2. Desactiva **"Confirm email"**
3. Guarda los cambios

#### c) Crear la tabla de tasks
En el **SQL Editor** de Supabase, ejecuta:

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
  on tasks for select using (auth.uid() = user_id);

create policy "Users can insert their own tasks"
  on tasks for insert with check (auth.uid() = user_id);

create policy "Users can update their own tasks"
  on tasks for update using (auth.uid() = user_id);

create policy "Users can delete their own tasks"
  on tasks for delete using (auth.uid() = user_id);
```

### 3. Configurar credenciales (IMPORTANTE)

#### ⚠️ NUNCA subas tus credenciales a GitHub

Las credenciales se guardan en `local.properties` que está en `.gitignore`.

1. Copia el archivo de ejemplo:
   ```bash
   cp local.properties.example local.properties
   ```

2. Edita `local.properties` y reemplaza con tus credenciales:
   ```properties
   SUPABASE_URL=https://tu-proyecto.supabase.co
   SUPABASE_ANON_KEY=tu_anon_key_aqui
   ```

3. ✅ `local.properties` NO se subirá a GitHub (está en .gitignore)

### 4. Compilar y ejecutar

```bash
./gradlew clean assembleDebug
```

O desde Android Studio:
- Sync Gradle
- Run 'app'

## 📁 Estructura del Proyecto

```
app/src/main/java/com/readychatai/supabaseexam/
├── data/
│   ├── model/          # DTOs y mappers
│   ├── remote/         # Data sources (Supabase)
│   └── repository/     # Implementaciones de repositorios
├── domain/
│   ├── model/          # Entidades del dominio
│   ├── repository/     # Interfaces de repositorios
│   └── usecase/        # Casos de uso
├── presentation/
│   ├── auth/           # Login y Signup
│   ├── tasks/          # CRUD de tareas
│   └── navigation/     # Navegación
├── di/                 # Módulos de Dagger Hilt
└── ui/theme/           # Tema y estilos
```

## ✨ Funcionalidades

### Autenticación
- ✅ Registro de usuarios (Sign Up)
- ✅ Inicio de sesión (Login)
- ✅ Cierre de sesión (Sign Out)
- ✅ Validación de email y contraseña
- ✅ Mensajes de error amigables

### Gestión de Tareas
- ✅ Crear tareas
- ✅ Listar tareas del usuario
- ✅ Editar tareas (título, descripción)
- ✅ Marcar como completadas
- ✅ Eliminar tareas
- ✅ Persistencia en Supabase
- ✅ Row Level Security (cada usuario solo ve sus tareas)

## 🔒 Seguridad

- **API Keys protegidas**: Las credenciales se guardan en `local.properties` (no se sube a Git)
- **BuildConfig**: Las keys se inyectan en tiempo de compilación
- **Row Level Security**: PostgreSQL RLS protege los datos por usuario
- **No hardcoded secrets**: Código limpio sin credenciales expuestas

## 🐛 Troubleshooting

### Error: "SUPABASE_URL not found"
- Verifica que `local.properties` existe y tiene tus credenciales
- Sync Gradle después de editar `local.properties`

### Error: "Failed to get user data"
- Desactiva la confirmación de email en Supabase (ver paso 2b)
- O configura SMTP en Supabase para enviar emails de confirmación

### Error de compilación con Supabase
- Verifica que estás usando la versión 2.0.0 de Supabase
- Clean y rebuild: `./gradlew clean build`

## 📝 Notas

- Este proyecto usa **Supabase 2.0.0** (versiones más nuevas pueden tener cambios en la API)
- Los mensajes de error están en **español**
- La UI usa **Material 3** Design

## 🤝 Contribuir

Si quieres contribuir:
1. Fork el proyecto
2. Crea una rama para tu feature
3. Commit tus cambios
4. Push a tu fork
5. Abre un Pull Request

## 📄 Licencia

Este proyecto es de código abierto para fines educativos.
