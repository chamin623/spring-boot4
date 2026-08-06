# 0.0 프로젝트 구성
스프링 부트 애플리케이션 = SpringBootDeveloperApplication 클래스 (앱 시작점) <br>
                        + build.gradle 파일 (앱 설정)
# 0.1 인텔리제이 설치 및 설정
## 인텔리제이란?
- 자바 통합 개발 환경 (IDE, SW)
- 이클립스와 양대산맥
- 버전: 얼티메이트(유료), <b>커뮤니티(무료) --> 교재에서 사용</b>

## 설치
(참고-<a id="교재 깃허브">교재 제공 깃허브 레퍼지토리<br>http://github.com/shinsunyoung/springboot-developer-4)
1. 설치 링크: https://www.jetbrains.com/ko-kr/idea/download
2. (윈도우)설치 옵션에서 'PATH에 "bin" 폴더 추가' 항목만 체크 후 설치 진행<br>
   (맥OS)인텔리제이 아이콘을 Applications 폴더로 끌어다놓은 후 아이콘 더블클릭하여 설치 진행

## 프로젝트 생성
1. "동의하였음을 확인합니다" 체크
2. 새 프로젝트 > 제너레이터의 스프링 부트
3. JDK에서 'JDK 다운로드' > Amazon Corretto 25.0.1 버전 선택
4. 언어: 자바, 타입: Gradle-Groovy, 자바 버전: 25, 이름: springboot-developer, 그룹: me.moonchamin (본인이름) > 다음 클릭
5. 스프링 부트 버전: 4.0.X (실습 편의 목적) > 생성 클릭
6. (선택)파일>설정>모양 및 동작>모양에서, 테마를 Light with Light Header로 변경

# 0.2 스프링 부트 4 프로젝트 실행
- build.gradle: 프로젝트의 빌드/의존성/실행 등을 정의하는 파일<br>
1. build.gradle 파일 속 dependencies 내부에 아래의 코드 추가 후, gradle에서 새로 고침
```
implementation 'org.springframework.boot:spring-boot-starter-web'
```
2. src/main/java/me.moonchamin.springbootdeveloper 하위의 SpringbootDeveloperApplication 클래스 우클릭>실행
3. localhost:8080 확인 -> Whitelavel Error Page 오류 페이지 -> 원인: 요청에 해당하는 페이지 없음
- 서버 실행 후 localhost:8080을 요청하면 index.html을 찾도록 설정되어 있음
4. src/main/recources/static/index.html 파일 생성 (내용은 자유롭게 작성)
5. 서버 재시작 후 페이지 확인 

# 0.3 포스트맨 설치
## 포스트맨이란?
- HTTP 요청을 보낼 수 있는 클라이언트 프로그램
- API 개발 후 웹브라우저에서 테스트하려면 여러 작업 필요 -> 포스트맨으로 쉽게 테스트
## 설치 & 실행
1. 설치 링크: https://www.postman.com/downloads
2. "Open Lightweight API Client" 버튼 클릭

# 0.4 저자에게 질문 방법
[교재 제공 레퍼지토리](#교재 깃허브)에서 챕터별 코드 확인 + 질문 가능<br>
질문 방법: 이슈 생성(제목 규칙: [장번호] 제목)

# 0.5 단축키
(생략)
## 단축키 변경/추가, 탐색
1. 설정>키맵
2. 원하는 기능 선택>"키보드 단축키 추가" 선택
3. (탐색하는 경우)검색바 오른쪽 돋보기 아이콘 클릭