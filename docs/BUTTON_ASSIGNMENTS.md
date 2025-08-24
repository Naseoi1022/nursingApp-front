# 🎯 버튼 기능 구현 배정표

## 📋 작업 배정 현황

### 👤 서이 - 로그인 & 공지사항 시스템
**담당 파일**: `LoginActivity.java`, `NoticeListFragment.java`, `WriteNoticeFragment.java`, `NoticeDetailFragment.java`

| Button ID | 설명 | 우선순위 | 예상공수 | 상태 |
|-----------|------|----------|----------|------|
| **로그인 시스템** |
| `btn_login` | 사용자 인증 (Guardian/Caregiver) | HIGH | 2일 | 📱 UI 완료 |
| **공지사항 관리** |
| `btn_publish` | 공지사항 게시 | HIGH | 1일 | 📱 UI 완료 |
| `btn_save_draft` | 임시저장 | HIGH | 1일 | 📱 UI 완료 |
| `btn_preview` | 미리보기 | MEDIUM | 1일 | 📱 UI 완료 |
| `btn_search` | 공지사항 검색 | MEDIUM | 1일 | 📱 UI 완료 |
| `btn_load_more` | 더 많은 공지 로드 | LOW | 0.5일 | 📱 UI 완료 |
| **공지사항 열람** |
| `NoticeDetailFragment` | 공지사항 상세보기 + 권한기반 수정/삭제 | HIGH | 1일 | ✅ 완료 |

**UI 구현 완료사항** (2025-08-24):
- ✅ LoginActivity UI 및 역할기반 버튼 배치
- ✅ NoticeListFragment 및 NoticeDetailFragment 완전 구현
- ✅ WriteNoticeFragment UI 및 입력 검증
- ✅ 권한기반 수정/삭제 버튼 표시 로직

**서버 개발자 구현 대기사항**:
- [ ] Spring Boot Security (JWT 토큰 인증)
- [ ] Spring Boot REST API (공지사항 CRUD)
- [ ] MySQL Full-text search (공지사항 검색)
- [ ] Room Database (임시저장 관리)

---

### 👤 결 - UI 최적화 및 회원가입 시스템 (2025-08-24 업데이트)
**담당 파일**: 전체 Fragment 레이아웃 최적화, 회원가입 시스템

| 작업 영역 | 설명 | 우선순위 | 예상공수 | 상태 |
|-----------|------|----------|----------|------|
| **GuardianChatSelectionFragment** | RecyclerView 최적화, FamilyChatSelectionAdapter 생성 | HIGH | 1일 | ✅ 완료 |
| **채팅 선택용 전용 어댑터** | 간소화된 UI 어댑터 완성 | HIGH | 1일 | ✅ 완료 |
| **회원가입 시스템** | RegisterActivity + 역할별 Fragment | HIGH | 2일 | ✅ 완료 |
| **공지사항 시스템** | NoticeDetailFragment + 권한 기반 UI | HIGH | 1일 | ✅ 완료 |
| **CaregiverMainFragment 통합** | 중복 버튼 제거 (4개→3개) | MEDIUM | 0.5일 | ✅ 완료 |
| **Material Design 통일화** | 전체 Fragment Purple 헤더 패턴 표준화 | MEDIUM | 1일 | ⏳ 대기 |

**기술 요구사항**:
- Material Design Components 최적화
- RecyclerView 성능 튜닝
- UI/UX 일관성 확보

---

### 👤 준호 - 지도 & 요양원 데이터 관리
**담당 파일**: `FindCareCenterFragment.java`, `CareCenterInfoFragment.java`, `CareCenterAdapter.java`

| Button ID | 설명 | 우선순위 | 예상공수 | 상태 |
|-----------|------|----------|----------|------|
| **지도 기능** |
| `지도 영역 구현` | 요양원 위치 표시 지도 | HIGH | 2일 | ❌ 구현 필요 |
| **요양원 데이터** |
| `btn_care_center_detail` | 요양원 상세정보 | HIGH | 1일 | 📱 UI 완료 |
| `btn_consultation` | 상담 예약 연결 | MEDIUM | 1일 | 📱 UI 완료 |
| **데이터 관리** |
| `CareCenterAdapter 구현` | RecyclerView 동적 데이터 로딩 | HIGH | 1일 | ✅ 완료 |
| `CareCenter 모델` | 데이터베이스 스키마 기반 모델 클래스 | MEDIUM | 0.5일 | ✅ 완료 |

**UI 구현 완료사항** (2025-08-24):
- ✅ FindCareCenterFragment RecyclerView 전환 완료
- ✅ CareCenterAdapter 및 CareCenter 모델 구현
- ✅ 동적 데이터 구조 (하드코딩 제거)
- ✅ CareCenterInfoFragment UI 레이아웃

**서버 개발자 구현 대기사항**:
- [ ] Google Maps API 또는 네이버 지도 API 통합
- [ ] Spring Boot REST API (요양원 데이터 CRUD)
- [ ] GPS 위치 권한 처리 및 위치기반 검색
- [ ] 실제 요양원 데이터베이스 연동

---

### 👤 정모 - 환자 정보 기록 및 열람
**담당 파일**: `CaregiverMealRecordFragment.java`, `CaregiverActivityRecordFragment.java`, `PatientDetailFragment.java`, `PatientAdapter.java`

| Button ID | 설명 | 우선순위 | 예상공수 | 상태 |
|-----------|------|----------|----------|------|
| **환자 기록 관리** |
| `btn_save` (meal) | 급여 내역 저장 | HIGH | 1일 | 📱 UI 완료 |
| `btn_save` (activity) | 활동 기록 저장 | HIGH | 1일 | 📱 UI 완료 |
| `btn_photo_capture` | 사진 촬영 및 업로드 | HIGH | 1일 | 📱 UI 완료 |
| `btn_photo_gallery` | 갤러리 선택 | MEDIUM | 0.5일 | 📱 UI 완료 |
| **환자 정보 열람** |
| `PatientListFragment 개선` | RecyclerView + PatientAdapter | HIGH | 1일 | ✅ 완료 |
| `Patient 모델` | 데이터베이스 스키마 기반 모델 | MEDIUM | 0.5일 | ✅ 완료 |
| `환자 상세정보 표시` | PatientDetailFragment UI | MEDIUM | 1일 | 📱 UI 완료 |
| `btn_send` | 개별 공지 전송 | LOW | 1일 | 📱 UI 완료 |

**UI 구현 완료사항** (2025-08-24):
- ✅ PatientListFragment RecyclerView 전환 완료
- ✅ PatientAdapter 및 Patient 모델 구현
- ✅ 환자 기록 Fragment UI 레이아웃 완성
- ✅ 사진 촬영/갤러리 버튼 UI 배치
- ✅ 동적 데이터 구조 (하드코딩 제거)

**서버 개발자 구현 대기사항**:
- [ ] Android Camera API + 권한 처리 구현
- [ ] Glide 이미지 압축 및 서버 업로드
- [ ] Spring Boot REST API (환자 데이터 CRUD)
- [ ] Room Database (로컬 데이터 지속성)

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