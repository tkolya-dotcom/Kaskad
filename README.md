# Каскад - Dance Studio SaaS

## Описание
Multi-tenant мобильное приложение для танцевальных студий. Управление студиями, расписанием, Telegram-like чатом, геймификацией (игры на позы/ритм), платежами.

**Backend**: Supabase PostgreSQL (RLS multi-tenant).

## Архитектура
- **app/**: Java 17, Hilt, Navigation. Role-based dashboards.
- **dance-games/**: Kotlin. Pose/Rhythm/Quiz games (MediaPipe/CameraX).
- **Supabase**: studios → profiles → classes → attendance → badges/chats.

## Бизнес-логика
1. **Studio Owner**: Create studio → Classes/Calendar → Attendance → Points.
2. **Child**: Games → XP/Badges → Leaderboard → Store (costumes).
3. **Chat**: Group/direct rooms, reactions, push.
4. **Monetization**: Subscriptions + class payments + IAP.

## Setup
```
./gradlew build
Supabase: import supabase_schema.sql
```

## TODOs
See TODO_*.md files.

**Build**: `minSdk 24, API 36`.
