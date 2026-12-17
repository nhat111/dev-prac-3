# Setup môi trường (Windows)

Cài theo đợt, **cần đến đâu cài đến đó**. Đợt 1 là bắt buộc trước A1; các đợt sau ghi rõ ngày cần.
Lệnh chạy trong **PowerShell**. Dùng `winget` (có sẵn trên Windows 10/11). Cài xong **mở lại terminal** để PATH cập nhật.

## Đợt 1 — Bắt buộc (trước A1)

### 1. Git
```powershell
winget install --id Git.Git -e
git config --global user.name  "Tên bạn"
git config --global user.email "email@cua.ban"
git config --global core.autocrlf true   # repo đã có .gitattributes giữ LF cho .sql/.yml/.sh
```

### 2. JDK 21
```powershell
winget install --id EclipseAdoptium.Temurin.21.JDK -e
```
Kiểm tra: `java -version` → `21.x`. Nếu sai version, đặt `JAVA_HOME` (System Properties → Environment Variables) trỏ tới thư mục JDK 21, ví dụ `C:\Program Files\Eclipse Adoptium\jdk-21...`, và đưa `%JAVA_HOME%\bin` lên đầu `Path`.

### 3. Maven 3.9+
Cách nhanh nhất (Scoop):
```powershell
Set-ExecutionPolicy -Scope CurrentUser RemoteSigned
irm get.scoop.sh | iex
scoop install maven
```
Hoặc thủ công: tải zip "Binary" ở maven.apache.org → giải nén vào `C:\tools\apache-maven-3.9.x` → thêm `...\bin` vào `Path`.
Kiểm tra: `mvn -v` → phải thấy `Apache Maven 3.9.x` và `Java version: 21`.

### 4. Editor: VS Code hoặc IntelliJ (chọn 1)

#### Cách A — VS Code
```powershell
winget install --id Microsoft.VisualStudioCode -e
# mở lại terminal rồi cài extension:
code --install-extension vscjava.vscode-java-pack        # Java: language server, debug, test, Maven
code --install-extension vmware.vscode-boot-dev-pack     # Spring Boot: dashboard, gợi ý application.yml
code --install-extension ms-azuretools.vscode-docker     # xem container/compose (cần từ A7)
```
Mở **thư mục gốc repo** (`code .` trong `dev-prac-3`), đợi góc dưới báo Java *Ready*. Lần đầu nó import 5 module Maven, mất vài phút.

Chỉ định JDK 21 cho project: `Ctrl+Shift+P` → **Preferences: Open User Settings (JSON)**, thêm (sửa đường dẫn cho khớp máy bạn):
```jsonc
"java.configuration.runtimes": [
  { "name": "JavaSE-21", "path": "C:\\Program Files\\Eclipse Adoptium\\jdk-21.0.x-hotspot", "default": true }
],
"java.configuration.updateBuildConfiguration": "automatic"
```
Để trong **User settings**, đừng tạo `.vscode/settings.json` trong repo vì `.gitignore` đã bỏ qua `.vscode/` và đường dẫn JDK mỗi máy mỗi khác.

Dùng hằng ngày:
| Việc | Trong VS Code |
|------|---------------|
| Chạy/debug app | Mở class `*Application` → bấm **Run / Debug** phía trên `main`, hoặc tab **Spring Boot Dashboard** |
| Chạy với profile `mysql` | Debug → *create a launch.json* → thêm `"args": "--spring.profiles.active=mysql"` |
| Chạy test | Tab **Testing** (bình) hoặc nút ▶ cạnh từng `@Test` |
| Maven | Panel **Maven** ở Explorer, hoặc gõ thẳng `mvn ...` trong terminal (`` Ctrl+` ``) |
| Terminal | Mặc định là PowerShell, mọi lệnh trong file này chạy được luôn |

Lỗi hay gặp với VS Code:
- Báo đỏ lung tung / không nhận class sau khi sửa `pom.xml`: `Ctrl+Shift+P` → **Java: Clean Java Language Server Workspace** → Restart.
- Báo `JavaSE-21 not found`: sai `path` trong `java.configuration.runtimes`.
- Lab12 (A25) vẫn cần VisualVM/JMC (Đợt 4), VS Code không có profiler sẵn.

#### Cách B — IntelliJ IDEA
```powershell
winget install --id JetBrains.IntelliJIDEA.Community -e
```
Mở **thư mục gốc repo** (có `pom.xml` cha) → IntelliJ tự nhận 5 module Maven. File → Project Structure → SDK = 21.

### 5. Clone & build thử
```powershell
git clone https://github.com/nhat111/dev-prac-3.git
cd dev-prac-3
mvn -q verify
```
Lần đầu tải dependency mất vài phút. Kết thúc không có `BUILD FAILURE` / `ERROR` là ổn (log Hibernate và cảnh báo Mockito "self-attaching" là bình thường).
Hiện tại test dùng H2 in-memory nên **chưa cần Docker** cho bước này.

## Đợt 2 — Docker (trước A7, lab04 MySQL; Testcontainers từ A12)

```powershell
winget install --id Docker.DockerDesktop -e
```
- Khi cài chọn **WSL 2 backend**. Nếu được hỏi: `wsl --install` rồi khởi động lại máy.
- Mở Docker Desktop, đợi trạng thái *Engine running*.
- Kiểm tra: `docker run --rm hello-world`
- RAM: Settings → Resources (backend WSL2 thì chỉnh trong `%UserProfile%\.wslconfig`, ví dụ `memory=6GB`). MySQL + 500k rows và LocalStack cần ≥ 4 GB cho Docker.

Thử lab04:
```powershell
cd labs/lab04-db
docker compose up -d
docker exec -it ftjava-mysql-lab04 mysql -uroot -proot shop
```
Cổng dùng trong repo (tránh đụng service sẵn có trên máy):

| Service | Cổng host | Lab |
|---------|-----------|-----|
| MySQL 8.4 | 3307 | lab04, order-service (profile `mysql`) |
| LocalStack | 4566 | lab09 |
| ElasticMQ / S3Mock (dự phòng) | 9324–9325 / 9090 | lab09 (`docker-compose.alt.yml`) |
| Postgres + pgvector | 5433 | lab13 |
| Ollama | 11434 | lab13 |

Chạy order-service với MySQL thật: bật MySQL của lab04 rồi `mvn -pl labs/order-service spring-boot:run "-Dspring-boot.run.profiles=mysql"`.

**Testcontainers** không cần cài thêm, chỉ cần Docker Desktop đang chạy khi `mvn verify`.

## Đợt 3 — AWS CLI (trước A19, lab09)
Không cần tài khoản AWS.
```powershell
winget install --id Amazon.AWSCLI -e
aws configure   # Access key: test, Secret: test, Region: ap-southeast-1, output: json
```
Lệnh `alias` trong README lab09 là cú pháp bash. Trên PowerShell dùng function (thêm vào `$PROFILE` để lần sau vẫn còn):
```powershell
function awsl { aws --endpoint-url=http://localhost:4566 @args }
awsl sqs list-queues
```
LocalStack lỗi/không chạy được → dùng `docker compose -f docker-compose.alt.yml up -d`.

## Đợt 4 — Công cụ perf (trước A25, lab12; tuỳ chọn)
```powershell
winget install --id k6.k6 -e        # load test
```
- **VisualVM**: tải zip ở visualvm.github.io, giải nén, chạy `bin\visualvm.exe`.
- **JDK Mission Control** (đọc file JFR): tải ở adoptium.net/jmc.

## Đợt 5 — Ollama (trước A27, lab13)
Cài native (có GPU thì tự dùng; không GPU thì chạy CPU, vẫn nên cài native thay vì Docker):
```powershell
winget install --id Ollama.Ollama -e
ollama pull qwen2.5:3b
ollama pull nomic-embed-text
ollama run qwen2.5:3b "Trả lời bằng JSON: {\"ok\": true}"
```
Model 7b và Postgres pgvector: làm theo [`labs/lab13-ai-integration/README.md`](../labs/lab13-ai-integration/README.md). Không có GPU: vẫn dùng Ollama native ở trên (chạy CPU, `3b` cho dev, `7b` chỉ khi eval). `docker compose --profile ollama-docker` chỉ dùng khi không cài native được: chậm hơn và ăn vào RAM giới hạn của WSL2.

## Đợt 6 — Python (trước A66)
```powershell
winget install --id astral-sh.uv -e
uv python install 3.12
```

## Lỗi hay gặp
| Triệu chứng | Cách xử lý |
|-------------|-----------|
| `mvn` báo `release version 21 not supported` | Maven đang dùng JDK cũ. `mvn -v` xem dòng `Java version`, sửa `JAVA_HOME`. |
| `'mvn' is not recognized` | Chưa thêm vào `Path` hoặc chưa mở lại terminal. |
| `Could not find a valid Docker environment` (Testcontainers) | Docker Desktop chưa chạy. Mở lên rồi chạy lại. |
| `port is already allocated` | Cổng bị chiếm: `netstat -ano \| findstr :3307` rồi tắt tiến trình đó, hoặc `docker ps` xem container cũ. |
| MySQL không có dữ liệu seed | Script init chỉ chạy lần đầu: `docker compose down -v` rồi `up -d` lại. |
| `review-pack.ps1 cannot be loaded` | `Set-ExecutionPolicy -Scope CurrentUser RemoteSigned` |
| File `.sql`/`.sh` lỗi `\r` trong container | File bị CRLF. `git add --renormalize .` rồi commit. |

## Checklist
- [ ] `git --version`
- [ ] `java -version` → 21
- [ ] `mvn -v` → 3.9.x, Java 21
- [ ] `mvn -q verify` ở gốc repo pass
- [ ] (A7) `docker run --rm hello-world`
- [ ] (A19) `awsl sqs list-queues`
- [ ] (A27) `ollama run qwen2.5:3b "hi"`
