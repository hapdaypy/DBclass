Porsche Korea DB Project SQL 실행 순서

1. 00_create_database_and_users.sql
   - DBTEST 데이터베이스가 없으면 생성합니다.
   - root / 1234, user1 / 1234 계정 권한을 설정합니다.
   - root 비밀번호는 변경하지 않으므로, MySQL root 비밀번호가 1234인 환경에서 실행합니다.

2. 01_schema.sql
   - 기존 View와 테이블을 삭제한 뒤 테이블을 다시 생성합니다.

3. 02_sample_data.sql
   - 기본 사용자, 차량, 고객, 판매 샘플 데이터를 삽입합니다.

4. 03_views_and_statistics.sql
   - 조회용 View와 통계 SQL을 생성합니다.

reset_db.sql
- DBTEST 데이터베이스 자체는 유지하고 View/테이블을 삭제한 뒤 다시 생성합니다.
- MySQL Workbench에서 SOURCE 명령이 동작하지 않으면 reset_db.sql 실행 후
  02_sample_data.sql, 03_views_and_statistics.sql을 직접 순서대로 실행합니다.

Java 프로그램의 "DB 초기화" 버튼은 DBTEST 데이터베이스 자체는 유지하고,
내부 View/테이블을 삭제한 뒤 01_schema.sql, 02_sample_data.sql,
03_views_and_statistics.sql을 순서대로 실행합니다.
