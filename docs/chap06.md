(블로그 실습 시작)
# 6.0 프로젝트 구조
계층: 브라우저 -> Controller -> Service -> Repository -> Domain -> DB
1. 클라이언트(브라우저): JSON 형태로 HTTP 요청 전송
2. (Spring: JSON을 DTO로 변경)
3. Controller: 요청을 보고 <b>적절한 메서드에 매핑</b>하여, 특정 로직 실행 및 데이터 반환,<br>
   Service 의 메서드 사용
4. Service: <b>DB에 접근</b>하는 메서드 작성, Repository의 메서드 사용
5. Repository: <b>DB CRUD</b> 메서드가 있는 인터페이스
6. Domain(DAO): 엔티티를 생성하여 DB와 연결

## DTO란
- DAO: DB와 연결되고, 데이터 조회/수정에 사용하는 객체
- DTO: 요청 데이터를 옮기는 <b>전달자 역할</b> 객체 <br>
-> Controller는 DTO 형식으로 요청을 받거나, 반환을 한다 <br>
-> 요청 종류에 따라 직접 DTO 코드 작성 <br>
-> DTO에 로직을 작성하지 않는다.

-> domain, repository는 처음 한 번만 작성하고, api를 작성할 때는 <b>service, dto, controller</b> 위주로 작성

# 6.1 API와 REST API
## API
- 클라이언트의 요청을 서버에 전달, 서버의 결과물을 클라이언트에 전달
- URL 형식
## REST API
- API의 URL 설계 방식
- 명확하고 이해하기 쉬운 API
- 특징: 서버/클라이언트 구조, 무상태, 캐시 처리 가능, 계층화, 인터페이스 일관성
- 장점: URL만 보고 API의 역할 파악 가능, 상태가 없음
- 사용 방법
  1. URL에 동사 쓰지 않기, 자원 표시
    ```
        /students/1                 --> o
        /get-students?student_id=1  --> x
    
        /articles/1                 --> o
        /articles/show/1            --> x
        /show/articles/1            --> x
    ```
  2. 동사는 HTTP 메서드로

## HTTP 메서드
- 서버에 요청을 하는 방법
- (URL에 작성되지 않음)
- 종류 (CRUD)
  - GET: 조회
  - POST: 추가
  - PUT: 수정
  - DELETE: 삭제

<hr>
(엔티티 및 API 실습 생략)

# 6.2 엔티티 구성
1. 디렉터리 구성: controller, service, repository, domain, dto
2. 스키마 설계: 블로그 테이블 -> id(pk), title, content
3. domain/Article: 클래스 생성, 엔티티로 지정, (롬복, 빌더 패턴 사용)
4. repository/BlogRepository: 인터페이스 생성, JpaRepository 인터페이스 상속받기

# 6.3 블로그 글 CRUD API 작성
## (1) 작성 흐름
1. service
2. (필요시)dto
3. controller
4. 테스트: 포스트맨
5. 테스트 코드

(↓ 파일 작성 순서만 파악하고 자세한 흐름은 코드로 확인해도 됨)
## (2) 글 작성 API
1. dto/AddArticleRequest: 글 추가 DTO 객체 정의, DTO -> 엔티티 변환 <br>
   (Article toEntity() 사용)
2. service/BlogService: Service 
3. BlogService - save(): AddArticleRequest DTO를 받아서, 엔티티로 변환 후, DB에 저장 
   (JPA 레포지토리 save() 사용)
4. controller/BlogApiController: Controller
5. BlogApiController - addArticle(): AddArticleRequest DTO를 받아서 service의 save() 사용하여 저장
6. 포스트맨 테스트
### 테스트 방법1 - H2 DB
7. H2 콘솔 활성화: build.gradle, application.yml
8. H2 DB 확인: localhost:8080/h2-console 접속 > password 제외하고 입력/로그인 <br>> 쿼리 작성/run
### 테스트 방법2 - 테스트 코드로 반복 작업 줄이기 -> chap6은 이 방법 사용
9. BlogApiControllerTest: BlogApiController에서 생성한 test 파일
10. BlogApiControllerTest - addArticle()

## (3) 글 목록 조회 API
1. BlogService - findAll(): DB의 모든 Article 객체를 반환 (JPA 레퍼지토리 findAll() 사용)
2. dto/ArticleResponse: 글 반환 DTO 객체 정의 (Article 게터 함수 사용)
3. BlogApiController - findAllArticles(): service의 findAll() 사용하여 찾은 데이터를 ArticleResponse DTO 묶음으로 반환
4. import.sql: 테스트용
5. 포스트맨 테스트
6. BlogApiControllerTest - findAllArticles()

## (4) 글 조회 API
1. BlogService - findById(): id를 받아서, 해당하는 데이터를 반환 <br>
   (JPA 레포지토리 findById() 사용)
2. BlogApiController - findArticle() : API의 id를 받아서, service의 findById() 사용하여 찾은 데이터를 Article 객체로 반환
3. BlogApiControllerTest - findArticle()

## (5) 글 삭제 API
1. BlogService - delete(): id를 받아서, 해당하는 데이터를 삭제 <br>
   (JPA 레포지토리 deleteById() 사용)
2. BlogApiController - deleteArticle(): API의 id를 받아서, service의 delete() 사용하여 데이터 삭제
3. 포스트맨 테스트
3. BlogApiControllerTest - deleteArticle()

## (6) 글 수정 API
### chap5 참고: 수정은 사전에 별도 코드 필요
1. domain/Article - update()
### 나머지는 다른 API와 동일
2. dto/UpdateArticleRequest: 글 수정 DTO 객체 정의
3. BlogService - update(): id와 UpdateArticleRequest DTO를 받고, 해당하는 데이터를 찾아서 수정한 후 반환 <br>
   (JPA 레포지토리 findById() 사용)<br>(Article update() 사용) &nbsp;&nbsp;&nbsp;&nbsp;<b>-> JPA 레포지토리의 update() 아님</b><br>
   (<b>@Transactional 사용</b>)
4. BlogApiController - updateArticle(): API의 id와 UpdateArticleRequest DTO를 받고, service의 update() 사용하여 수정한 데이터를 Article 객체로 반환
5. 포스트맨 테스트
6. BlogApiControllerTest - updateArticle()

