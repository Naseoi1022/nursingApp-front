# 🎯 Fragment별 버튼 기능 매핑

## 📋 굵직한 Fragment별 버튼 정리

---

## 🏠 **메인 네비게이션**

### 1. **GuardianMainFragment**
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `btn_patient_list` | 내가족보기 → PatientListFragment | ✅ 완료 |
| `btn_news_menu` | 소식 메뉴 → GuardianNewsFragment | ✅ 완료 |
| `btn_chat` | 요양원과 채팅 → ChatFragment | ✅ 완료 |
| `btn_schedule` | 일정확인 → ScheduleFragment | ✅ 완료 |

### 2. **CaregiverMainFragment**
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `btn_recipient_list` | 수급자 리스트 → PatientListFragment(caregiver) | ✅ 완료 |
| `btn_notices` | 공지사항 → WriteNoticeFragment | ✅ 완료 |
| `btn_consultation_schedule` | 면담/면회/상담 일정 → ScheduleFragment | ✅ 완료 |
| `btn_schedule_management` | 일정 관리 → ScheduleFragment(management) | ✅ 완료 |

---

## 📰 **정보 관리**

### 3. **GuardianNewsFragment** - 뉴스 허브
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `card_notice_list` | 공지사항 목록 | ❌ 구현필요 |
| `card_patient_photos` | 입소자 사진 갤러리 | ❌ 구현필요 |
| `card_health_updates` | 건강상태 확인 | ❌ 구현필요 |
| `card_activities` | 활동내역 | ❌ 구현필요 |
| `card_meal_menu` | 식단표 | ❌ 구현필요 |
| `card_events` | 행사소식 | ❌ 구현필요 |

### 4. **NoticeListFragment** - 공지사항 목록
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `btn_write_notice` | 공지사항 작성 | ❌ 구현필요 |
| `fab_write_notice` | 공지사항 작성 (FAB) | ❌ 구현필요 |
| `btn_search` | 공지사항 검색 | ❌ 구현필요 |
| `btn_load_more` | 더 많은 공지 로드 | ❌ 구현필요 |

### 5. **WriteNoticeFragment** - 공지사항 작성
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `btn_save_draft` | 임시저장 | ❌ 구현필요 |
| `btn_attach_image` | 이미지 첨부 | ❌ 구현필요 |
| `btn_attach_file` | 파일 첨부 | ❌ 구현필요 |
| `btn_preview` | 미리보기 | ❌ 구현필요 |
| `btn_publish` | 게시하기 | ❌ 구현필요 |

---

## 💬 **소통**

### 6. **ChatFragment** - 채팅 시스템
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `btn_attachment` | 파일 첨부 | ❌ 구현필요 |
| `fab_send_message` | 메시지 전송 | ❌ 구현필요 |

---

## 📅 **일정 관리**

### 7. **ScheduleFragment** - 캘린더
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `btn_prev_month` | 이전 달 | ✅ 완료 |
| `btn_next_month` | 다음 달 | ✅ 완료 |
| `btn_add_schedule` | 일정 추가 | ❌ 구현필요 |
| `btn_quick_medical` | 진료 일정 추가 | ❌ 구현필요 |
| `btn_quick_therapy` | 물리치료 일정 추가 | ❌ 구현필요 |
| `btn_quick_activity` | 활동프로그램 일정 추가 | ❌ 구현필요 |
| `btn_quick_family_visit` | 가족면회 일정 추가 | ❌ 구현필요 |

---

## 👥 **환자 관리**

### 8. **PatientListFragment** - 환자/수급자 목록
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `btn_patient1_meal` | 환자1 소식 작성 | ❌ 구현필요 |
| `btn_patient1_activity` | 환자1 보호자 연락 | ❌ 구현필요 |
| `btn_patient2_meal` | 환자2 소식 작성 | ❌ 구현필요 |
| `btn_patient2_activity` | 환자2 보호자 연락 | ❌ 구현필요 |
| `btn_patient3_meal` | 환자3 소식 작성 | ❌ 구현필요 |
| `btn_patient3_activity` | 환자3 보호자 연락 | ❌ 구현필요 |

### 9. **CaregiverPatientDetailFragment** - 환자 상세 관리
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `btn_meal_record` | 급여 내역 입력 | ❌ 구현필요 |
| `btn_activity_record` | 활동 프로그램 입력 | ❌ 구현필요 |
| `btn_individual_notice` | 개별 공지 작성 | ❌ 구현필요 |

---

## 📝 **기록 관리**

### 10. **CaregiverMealRecordFragment** - 급여 기록
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `btn_save` | 급여 내역 저장 | ❌ 구현필요 |

### 11. **CaregiverActivityRecordFragment** - 활동 기록
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `btn_photo_capture` | 사진 촬영 | ❌ 구현필요 |
| `btn_photo_gallery` | 갤러리 선택 | ❌ 구현필요 |
| `btn_save` | 활동 기록 저장 | ❌ 구현필요 |

### 12. **CaregiverIndividualNoticeFragment** - 개별 공지
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `btn_priority_urgent` | 긴급 우선순위 설정 | ❌ 구현필요 |
| `btn_priority_important` | 중요 우선순위 설정 | ❌ 구현필요 |
| `btn_priority_normal` | 일반 우선순위 설정 | ❌ 구현필요 |
| `btn_send` | 개별 공지 전송 | ❌ 구현필요 |

---

## 🏥 **요양원 찾기**

### 13. **FindCareCenterFragment** - 요양원 검색
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `btn_detail_1` | 요양원1 상세정보 | ❌ 구현필요 |
| `btn_detail_2` | 요양원2 상세정보 | ❌ 구현필요 |
| `btn_detail_3` | 요양원3 상세정보 | ❌ 구현필요 |

### 14. **CareCenterInfoFragment** - 요양원 정보
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `btn_consultation` | 상담 예약 | ❌ 구현필요 |

### 15. **ConsultationFragment** - 상담 신청
| Button ID | 기능 | 구현상태 |
|-----------|------|----------|
| `btn_submit` | 상담 신청하기 | ❌ 구현필요 |

---

## 📊 **구현 현황 요약**

### ✅ **완료된 기능** (12개)
- 메인 네비게이션 (Guardian/Caregiver)
- 캘린더 기본 조작 (이전/다음 달)

### ❌ **구현 필요한 기능** (58개)
- 모든 비즈니스 로직
- 데이터 저장/로드
- 파일/이미지 처리
- 실시간 통신

### 🗑️ **제거된 기능**
- 채팅 빠른 답장 버튼 3개 (불필요한 기능으로 판단하여 제거)

### 🎯 **우선순위**
1. **HIGH**: 환자 관리, 공지사항, 기록 저장
2. **MEDIUM**: 채팅, 일정 추가, 파일 첨부
3. **LOW**: 요양원 찾기, 상담 예약

---

*작성일: 2024-01-19*  
*Fragment 기반 단순화 버전*