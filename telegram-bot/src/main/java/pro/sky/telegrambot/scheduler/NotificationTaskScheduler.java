package pro.sky.telegrambot.scheduler;

import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import com.pengrad.telegrambot.response.SendResponse;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import pro.sky.telegrambot.model.NotificationTask;
import pro.sky.telegrambot.repository.NotificationTaskRepository;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class NotificationTaskScheduler {
    private final NotificationTaskRepository  notificationTaskRepository;
    private final TelegramBot telegramBot;

    public NotificationTaskScheduler(NotificationTaskRepository notificationTaskRepository, TelegramBot telegramBot) {
        this.notificationTaskRepository = notificationTaskRepository;
        this.telegramBot = telegramBot;
    }

    @Scheduled(cron = "0 0/1 * * * *")
    public void checkNotifications(){
        LocalDateTime currentDateTime = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);

        List<NotificationTask> tasks = notificationTaskRepository.findAllByNotificationDate(currentDateTime);
        System.out.println("Найдено задач: " + tasks.size());
        tasks.forEach(task -> {
            SendMessage message = new SendMessage(task.getChatId(), task.getNotificationText());
            SendResponse response = telegramBot.execute(message);
            if (response.isOk()) {
                notificationTaskRepository.delete(task);

            }
        });
    }
}
