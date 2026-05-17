# task-tracker-cli

terminalden gorev takip etmek icin kucuk bir java aracidir. ufak ufak isleri bir yere yazmak istiyorum ama jira/notion acmak istemiyorum diyenler icin :)

her sey json bir dosyaya yaziliyor (`~/.task-tracker/tasks.json`). external dependency yok, sadece jdk yetiyo.

## neden yazdim

uzun zamandir tmux pane'lerinde post-it gibi not tutuyodum, hep kayboluyodu. cli tarafinda da hosuma giden bir sey bulamayinca kendi yazdim. amac sade olsun, terminalden cikmadan add/list yapayim.

## kurulum

build icin sadece jdk 17+ lazim.

```bash
git clone https://github.com/bsyilmaz/task-tracker-cli.git
cd task-tracker-cli
./build.sh
```

build.sh icindeki javac + jar adimlari `task-tracker.jar` dosyasini olusturur.

isterseniz daha rahat kullanmak icin .bashrc/.zshrc'ye bir alias atabilirsiniz:

```bash
alias tt='java -jar /tam/yol/task-tracker.jar'
```

## kullanim

```bash
tt add "kahve al"
tt add "haftalik rapor yaz"
tt list
tt status 2 in-progress
tt update 1 "kahve ve sut al"
tt status 1 done
tt delete 1
```

filtreli liste:

```bash
tt list todo
tt list in-progress
tt list done
```

## ornek cikti

```
$ tt list
#1  [todo]         kahve al
#2  [in-progress]  haftalik rapor yaz
#3  [done]         e-postalara cevap ver
```

## ornek json

```json
[
  {"id": 1, "description": "kahve al", "status": "TODO", "createdAt": "2026-05-17T09:12:33Z", "updatedAt": "2026-05-17T09:12:33Z"}
]
```

isterseniz dosyayi farkli bir yere koyabilirsiniz:

```bash
TASK_TRACKER_FILE=./benim-gorevlerim.json tt list
```

## proje yapisi

```
src/main/java/com/bsyilmaz/tasktracker/
├── Main.java
├── cli/CommandRouter.java
├── command/         # add, list, update, status, delete, help
├── model/           # Task, TaskStatus
└── storage/         # TaskRepository + JsonTaskRepository + Json yardimcisi
```

`Json.java` icinde minik bir recursive descent parser var. amac stdlib disinda hicbirseye bagimli olmamak. tabi bu jackson/gson degil, sadece bizim kullandigimiz formata yetecek kadar.

## todo (ironik bir sekilde)

- [ ] tarih bilgisini insanca goster ("3 saat once" gibi)
- [ ] tag/etiket destegi
- [ ] basit arama (`tt search "rapor"`)

## lisans

MIT
