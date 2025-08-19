# 🎯 버튼 기능 구현 배정표

## 📋 작업 배정 현황

### 👤 팀원 A - 채팅 시스템
**담당 파일**: `ChatFragment.java`, `fragment_chat.xml`

| Button ID | 설명 | 우선순위 | 예상공수 | 상태 |
|-----------|------|----------|----------|------|
| `fab_send_message` | 메시지 전송 | HIGH | 2일 | 🔄 진행중 |
| `btn_attachment` | 파일 첨부 | MEDIUM | 1일 | ⏳ 대기 |
~~삭제된 기능들 (사용자 피드백 반영)~~
- ~~`btn_quick_reply_1~3`: 빠른답장 버튼 (불필요 기능으로 제거됨)~~

**기술 요구사항**:
- Spring Boot WebSocket + STOMP (실시간 메시징)
- AWS S3 (파일 업로드)
- Room Database (메시지 로컬 캐싱)

---

### 👤 팀원 B - 공지사항 관리
**담당 파일**: `NoticeListFragment.java`, `WriteNoticeFragment.java`

| Button ID | 설명 | 우선순위 | 예상공수 | 상태 |
|-----------|------|----------|----------|------|
| `btn_publish` | 공지사항 게시 | HIGH | 1일 | 🔄 진행중 |
| `btn_save_draft` | 임시저장 | HIGH | 1일 | ⏳ 대기 |
| `btn_preview` | 미리보기 | MEDIUM | 1일 | ⏳ 대기 |
| `btn_search` | 공지사항 검색 | MEDIUM | 1일 | ⏳ 대기 |
| `btn_load_more` | 더 많은 공지 로드 | LOW | 0.5일 | ⏳ 대기 |

**기술 요구사항**:
- Spring Boot REST API (공지사항 CRUD)
- Room Database (임시저장 관리)
- MySQL Full-text search (공지사항 검색)

---

### 👤 팀원 C - 보호자 뉴스 허브
**담당 파일**: `GuardianNewsFragment.java`, `fragment_guardian_news.xml`

| Button ID | 설명 | 우선순위 | 예상공수 | 상태 |
|-----------|------|----------|----------|------|
| `card_notice_list` | 공지사항 카드 | HIGH | 0.5일 | 🔄 진행중 |
| `card_patient_photos` | 입소자 사진 카드 | HIGH | 1일 | ⏳ 대기 |
| `card_health_updates` | 건강상태 카드 | MEDIUM | 1일 | ⏳ 대기 |
| `card_activities` | 활동내역 카드 | MEDIUM | 1일 | ⏳ 대기 |
| `card_meal_menu` | 식단표 카드 | LOW | 0.5일 | ⏳ 대기 |
| `card_events` | 행사소식 카드 | LOW | 0.5일 | ⏳ 대기 |

**기술 요구사항**:
- Glide (이미지 로딩 및 캐싱)
- Material Design Card components
- Spring Boot 컨텐츠 집계 API

---

### 👤 팀원 D - 요양원 직원 기록 관리
**담당 파일**: `CaregiverMealRecordFragment.java`, `CaregiverActivityRecordFragment.java`

| Button ID | 설명 | 우선순위 | 예상공수 | 상태 |
|-----------|------|----------|----------|------|
| `btn_save` (meal) | 급여 내역 저장 | HIGH | 1일 | 🔄 진행중 |
| `btn_photo_capture` | 사진 촬영 | HIGH | 1일 | ⏳ 대기 |
| `btn_photo_gallery` | 갤러리 선택 | HIGH | 0.5일 | ⏳ 대기 |
| `btn_save` (activity) | 활동 기록 저장 | MEDIUM | 1일 | ⏳ 대기 |
| `btn_send` | 개별 공지 전송 | MEDIUM | 1일 | ⏳ 대기 |

**기술 요구사항**:
- Android Camera API + 권한 처리
- Glide 이미지 압축 및 변환
- Material Design 폼 검증
- Room Database (로컬 데이터 지속성)

---

## 🔄 일일 체크인 템플릿

### 오늘의 진행상황 (날짜: _______)

**팀원 A**:
- ✅ 완료: 
- 🔄 진행중: 
- ⚠️ 블로커: 
- 📅 내일 계획: 

**팀원 B**:
- ✅ 완료: 
- 🔄 진행중: 
- ⚠️ 블로커: 
- 📅 내일 계획: 

**팀원 C**:
- ✅ 완료: 
- 🔄 진행중: 
- ⚠️ 블로커: 
- 📅 내일 계획: 

**팀원 D**:
- ✅ 완료: 
- 🔄 진행중: 
- ⚠️ 블로커: 
- 📅 내일 계획: 

---

## 🚨 공통 이슈 추적

### 해결 필요한 공통 이슈
- [ ] Spring Boot API 엔드포인트 확정 (RESTful 설계)
- [x] ~~MySQL 데이터베이스 스키마 설계~~ (조원 협의 완료 - projectTable.txt 참조)
- [ ] 채팅 시스템 테이블 추가 필요 (chat_room, chat_message)
- [ ] 공통 유틸리티 클래스 작성 (NetworkUtils, ImageUtils 등)
- [ ] 공통 에러 처리 (GlobalExceptionHandler + 토스트 메시지)

### 의존성 충돌 방지
- [ ] DashboardActivity.navigateToFragment() 표준화
- [ ] Bundle arguments key 통일 (KEY_USER_ROLE, KEY_PATIENT_NAME 등)
- [ ] Constants 클래스 작성 (API endpoints, Fragment keys)
- [ ] Git feature branch 전략 수립 (feature/button-functionality 패턴)

---