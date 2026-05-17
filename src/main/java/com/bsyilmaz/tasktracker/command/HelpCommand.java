package com.bsyilmaz.tasktracker.command;

public final class HelpCommand implements Command {

    @Override
    public String name() {
        return "help";
    }

    @Override
    public int execute(String[] args) {
        System.out.println("""
                task-tracker - terminal tabanli gorev takipcisi

                kullanim:
                  task-tracker <komut> [argumanlar]

                komutlar:
                  add <aciklama>                   yeni gorev olustur
                  list [todo|in-progress|done]     gorevleri listele (filtreleyebilirsin)
                  update <id> <yeni aciklama>      gorev aciklamasini degistir
                  status <id> <durum>              gorev durumunu degistir
                  delete <id>                      gorev sil
                  help                             bu yardim metnini goster

                ortam degiskenleri:
                  TASK_TRACKER_FILE   ozel saklama dosyasi yolu
                                      (varsayilan: ~/.task-tracker/tasks.json)
                """);
        return 0;
    }
}
