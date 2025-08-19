# CodeRelief 프로젝트 구현 진행 상황

## 📋 프로젝트 개요
**CodeRelief**는 요양원 관리 시스템으로, 보호자와 요양원 직원 간의 소통과 환자 관리를 위한 Android 애플리케이션입니다.

### 주요 사용자 그룹
- **보호자 (Guardian)**: 가족의 요양원 생활 정보 조회
- **요양원 직원 (Caregiver)**: 환자 정보 입력 및 관리

---

## 🎯 개발 방향
- **깡통 UI 디자인**: 기본적인 화면 전환과 네비게이션에 집중
- **참고 프로젝트**: `C:\Users\hking\AndroidStudioProjects\codereleif1` 의 UI 구조 분석 및 적용
- **Korean 언어**: 모든 UI 요소는 한국어로 구현
- **Material Design**: 일관된 디자인 시스템 적용

---

## 🏗️ 아키텍처 구조

### Application Flow
```
MainActivity (메인 화면)
├── 주변 요양원 찾기 → DashboardActivity → FindCareCenterFragment
└── 로그인/회원가입 → LoginActivity → DashboardActivity
    ├── Guardian Role → GuardianMainFragment
    └── Caregiver Role → CaregiverMainFragment
```

### Fragment-Based Navigation
- **DashboardActivity**: 중앙 네비게이션 허브
- **Role-based UI**: 사용자 역할에 따른 서로 다른 인터페이스 제공
- **Fragment Arguments**: Bundle을 통한 데이터 전달

---

## ✅ 완료된 구현 사항

### 1. 기본 구조 설정
- [x] MainActivity 레이아웃 수정 (2버튼 구조)
- [x] LoginActivity 간소화 (역할 기반 로그인)
- [x] DashboardActivity 네비게이션 시스템
- [x] 기본 Fragment들 구조 정의

### 2. 보호자 (Guardian) 화면 구현
#### 참고: `GuardianAdditionalScreens.kt`

**GuardianMainFragment**
- [x] 4개 메뉴 버튼: 내가족보기, 소식메뉴, 요양원과 채팅, 일정확인

**PatientListFragment (보호자용)**
- [x] 환자 카드 기반 레이아웃
- [x] 3명의 샘플 환자: 김영희(80세,101호), 박철수(85세,102호), 이미영(78세,103호)
- [x] 각 카드별 2개 버튼: "소식 작성", "보호자 연락"
- [x] 소식 작성 → NewsWriteFragment 이동 (미구현)
- [x] 보호자 연락 → ChatFragment 이동

**PatientDetailFragment (정보 조회용)**
- [x] 급여 정보 표시 (식사현황, 투약현황, 건강상태)
- [x] 활동 정보 표시 (오전/오후/저녁 활동 내역)
- [x] detail_type 파라미터로 급여/활동 구분
- [x] 깔끔한 카드 기반 레이아웃

### 3. 요양원 직원 (Caregiver) 화면 구현
#### 참고: `CaregiverAdditionalScreens.kt`

**CaregiverMainFragment**
- [x] 4개 메뉴 버튼: 수급자 리스트, 공지사항, 면담/면회/상담 일정, 일정 관리
- [x] 공지사항 버튼: WriteNoticeFragment로 직접 연결 (codeRelef1 참조 구현 패턴)

**PatientListFragment (직원용)**
- [x] 역할 기반 버튼 기능 차별화
- [x] 직원: 소식 작성 + 보호자 연락 버튼
- [x] 보호자: 정보 조회용 버튼 (기존 기능 유지)

**CaregiverPatientDetailFragment**
- [x] 환자 기본 정보 표시 (나이, 방호실, 요양등급, 입소일, 보호자 정보)
- [x] 3개 입력 메뉴: 급여 내역 입력, 활동 프로그램 입력, 개별 공지 작성
- [x] 각 메뉴별 적절한 색상 구분

**CaregiverMealRecordFragment**
- [x] 식사 현황 입력 (아침, 점심, 저녁)
- [x] 투약 현황 입력 (복용 약물 및 시간)
- [x] 건강상태 입력 (체온, 혈압, 혈당)
- [x] 특이사항 입력
- [x] 필수 필드 유효성 검사
- [x] 저장 완료 시 이전 화면으로 복귀

**CaregiverActivityRecordFragment**
- [x] 활동 정보 입력 (제목, 시간, 내용, 참여도)
- [x] 사진 업로드 영역 (촬영/갤러리 선택)
- [x] 사진 설명 입력
- [x] 저장 기능 및 네비게이션

**CaregiverIndividualNoticeFragment**
- [x] 우선순위 선택 (긴급/중요/일반)
- [x] 우선순위별 버튼 색상 변경
- [x] 공지 제목/내용 입력
- [x] 보호자 전용 공지 전송 기능

### 4. 공통 기능
**ScheduleFragment**
- [x] 역할별 접근 권한 (보호자: 조회, 직원: 관리)
- [x] management_mode 파라미터로 기능 구분
- [x] 캘린더 기반 일정 관리
- [x] 대기 중인 신청 표시 (직원용)

---

## 📁 주요 파일 구조

### Java Fragments
```
com.example.coderelief.fragments/
├── GuardianMainFragment.java          // 보호자 메인 메뉴
├── CaregiverMainFragment.java         // 직원 메인 메뉴
├── PatientListFragment.java          // 환자 목록 (역할별 기능 분화)
├── PatientDetailFragment.java        // 환자 정보 조회
├── CaregiverPatientDetailFragment.java    // 직원용 환자 관리
├── CaregiverMealRecordFragment.java       // 급여 내역 입력
├── CaregiverActivityRecordFragment.java   // 활동 프로그램 입력
├── CaregiverIndividualNoticeFragment.java // 개별 공지 작성
├── ScheduleFragment.java             // 일정 관리
├── ChatFragment.java                 // 채팅 기능
├── ConsultationFragment.java         // 상담 신청
└── 기타 Fragment들...
```

### Layout Files
```
res/layout/
├── activity_main.xml                 // 메인 화면 (2버튼)
├── fragment_guardian_main.xml        // 보호자 메인 메뉴
├── fragment_caregiver_main.xml       // 직원 메인 메뉴
├── fragment_patient_list.xml         // 환자 목록 카드
├── fragment_patient_detail.xml       // 환자 정보 조회
├── fragment_caregiver_patient_detail.xml      // 직원용 환자 관리
├── fragment_caregiver_meal_record.xml         // 급여 내역 입력 폼
├── fragment_caregiver_activity_record.xml     // 활동 프로그램 입력 폼
├── fragment_caregiver_individual_notice.xml   // 개별 공지 작성 폼
└── 기타 Layout들...
```

---

## 🎨 디자인 시스템

### Color Scheme
- **Primary Purple**: `@color/purple_500` - 주요 기능 버튼
- **Secondary Teal**: `@color/teal_700` - 보조 기능 버튼  
- **Dark Purple**: `@color/purple_700` - 강조 기능 버튼
- **Error Red**: `android.R.color.holo_red_dark` - 긴급 알림

### UI Components
- **MaterialCardView**: 정보 표시 카드
- **TextInputLayout**: 일관된 입력 필드
- **Button**: Material Design 3 스타일
- **ScrollView**: 긴 내용의 스크롤 지원

---

## 🔄 사용자 플로우

### 보호자 플로우
```
로그인 (Guardian) → GuardianMainFragment
├── 내가족보기 → PatientListFragment → 소식 작성 / 보호자 연락
├── 소식 메뉴 → GuardianNewsFragment
├── 요양원과 채팅 → ChatFragment
└── 일정확인 → ScheduleFragment (읽기 전용)
```

### 요양원 직원 플로우
```
로그인 (Caregiver) → CaregiverMainFragment
├── 수급자 리스트 → PatientListFragment → 소식 작성 / 보호자 연락
├── 공지사항 → WriteNoticeFragment (직접 공지사항 작성)
├── 면담/면회/상담 일정 → ScheduleFragment
└── 일정 관리 → ScheduleFragment (관리 모드)
```

### 직원 환자 관리 플로우
```
수급자 리스트 → 환자 선택 → CaregiverPatientDetailFragment
├── 급여 내역 입력 → CaregiverMealRecordFragment
├── 활동 프로그램 입력 → CaregiverActivityRecordFragment  
└── 개별 공지 작성 → CaregiverIndividualNoticeFragment
```

---

## ⚙️ 기술적 구현 사항

### Navigation Pattern
- **Intent-based**: Activity 간 이동
- **Fragment Transaction**: Activity 내 Fragment 교체
- **Bundle Arguments**: 데이터 전달
- **Back Stack**: 네비게이션 히스토리 관리

### Data Handling
- **Role-based Access**: `user_role` 파라미터 활용
- **Patient Context**: `patient_name` 기반 환자별 기능
- **Validation**: 필수 입력 필드 검증
- **Toast Feedback**: 사용자 액션에 대한 즉시 피드백

### Code Organization
- **Fragment per Screen**: 화면별 Fragment 분리
- **Shared Layouts**: 공통 디자인 패턴 재사용
- **Consistent Naming**: 명확한 네이밍 컨벤션
- **Korean Comments**: 한국어 주석으로 가독성 향상

---

## 🚧 미완성/예정 작업

### 단기 작업 (UI 구조 완성)
- [ ] NewsWriteFragment 구현 (소식 작성 화면)
- [ ] FindCareCenterFragment 상세 구현
- [ ] GuardianNewsFragment 뉴스 피드 구현
- [ ] NoticeListFragment 공지사항 목록

### 중기 작업 (기능 개선)
- [ ] 실제 데이터베이스 연동
- [ ] 네트워크 API 통신
- [ ] 이미지 업로드 기능 구현
- [ ] 실시간 채팅 기능
- [ ] 캘린더 컴포넌트 개선
- [ ] 사용자 인증 시스템

### 장기 작업 (고도화)
- [ ] 푸시 알림 시스템
- [ ] 다국어 지원
- [ ] 접근성 개선
- [ ] 성능 최적화
- [ ] 보안 강화

---

## 📝 개발 노트

### 주요 결정사항
1. **깡통 UI 접근**: 복잡한 비즈니스 로직 대신 화면 전환에 집중
2. **역할 기반 UI**: 같은 화면도 사용자 역할에 따라 다른 동작
3. **참고 프로젝트 활용**: codereleif1의 Compose UI를 Android View로 변환
4. **한국어 우선**: 모든 텍스트를 한국어로 구현

### 코딩 컨벤션
- **파일명**: PascalCase (Fragment, Activity)
- **변수명**: camelCase  
- **리소스 ID**: snake_case (btn_patient_list)
- **색상**: semantic naming (@color/purple_500)

### 버전 관리
- **Target SDK**: 35
- **Min SDK**: 24
- **Gradle**: 8.12.0
- **Material Design**: 3.x

---

## 🏁 현재 상태

### ✅ 완료된 화면
- 메인 화면 (MainActivity)
- 로그인 화면 (LoginActivity) 
- 보호자 메인 메뉴 (GuardianMainFragment)
- 요양원 직원 메인 메뉴 (CaregiverMainFragment)
- 환자 목록 (PatientListFragment) - 역할별 기능 분화
- 환자 정보 조회 (PatientDetailFragment)
- 직원용 환자 관리 (CaregiverPatientDetailFragment)
- 급여 내역 입력 (CaregiverMealRecordFragment)
- 활동 프로그램 입력 (CaregiverActivityRecordFragment)
- 개별 공지 작성 (CaregiverIndividualNoticeFragment)
- 일정 관리 (ScheduleFragment)

### 🔧 현재 작업 가능한 플로우
1. **메인 → 로그인 → 역할별 메인 메뉴** ✅
2. **보호자: 내가족보기 → 환자 선택 → 소식작성/보호자연락** ✅
3. **직원: 수급자리스트 → 환자 선택 → 관리 메뉴 → 각종 입력 화면** ✅
4. **일정 관리 (역할별 권한 차별화)** ✅

### 📊 진행률
- **UI 구조**: 85% 완성
- **기본 네비게이션**: 90% 완성  
- **데이터 연동**: 10% (Mock 데이터만)
- **고급 기능**: 5%

---

## 📈 최근 변경 사항

### 2024-01-19: Caregiver 공지사항 네비게이션 개선
**변경 내용**: `CaregiverMainFragment.java:52-54`
- **이전**: 공지사항 버튼 → `NoticeListFragment` (공지사항 목록 조회)
- **현재**: 공지사항 버튼 → `WriteNoticeFragment` (공지사항 직접 작성)

**배경**: codeRelef1 프로젝트의 `WriteNoticeScreenPreview` 패턴을 참조하여 caregiver가 공지사항을 클릭할 때 바로 작성 화면으로 이동하도록 수정. 보호자는 여전히 공지사항 조회만 가능하며, 직원은 공지사항 작성에 직접 접근 가능.

**영향받는 파일**:
- `CaregiverMainFragment.java` - 네비게이션 로직 수정
- `CLAUDE.md` - 아키텍처 문서 업데이트
- `IMPLEMENTATION_PROGRESS.md` - 구현 현황 문서 업데이트

---

*마지막 업데이트: 2024년 1월 19일*
*프로젝트 경로: C:\CodeRelief*
*참고 프로젝트: C:\Users\hking\AndroidStudioProjects\codereleif1*