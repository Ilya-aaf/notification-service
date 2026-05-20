package com.itm.space.ilyaaaf.notificationservice.scheduler;

import com.itm.space.ilyaaaf.notificationservice.model.entity.EmailInbox;
import com.itm.space.ilyaaaf.notificationservice.model.entity.PushInbox;
import com.itm.space.ilyaaaf.notificationservice.model.entity.SmsInbox;
import com.itm.space.ilyaaaf.notificationservice.model.entity.TelegramInbox;
import com.itm.space.ilyaaaf.notificationservice.repository.EmailInboxRepository;
import com.itm.space.ilyaaaf.notificationservice.repository.PushInboxRepository;
import com.itm.space.ilyaaaf.notificationservice.repository.SmsInboxRepository;
import com.itm.space.ilyaaaf.notificationservice.repository.TelegramInboxRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationInboxScheduler {

    private final SmsInboxRepository smsInboxRepository;
    private final EmailInboxRepository emailInboxRepository;
    private final PushInboxRepository pushInboxRepository;
    private final TelegramInboxRepository telegramInboxRepository;

    @Value("${inbox.batch-size}")
    private int batchSize;

    @Scheduled(fixedDelayString = "${inbox.delay-ms}")
    public void processSmsInbox() {
        List<SmsInbox> pendingRecords = smsInboxRepository
                .findByProcessedFalseOrderByCreatedAtAsc(PageRequest.of(0, batchSize));

        if (pendingRecords.isEmpty()) {
            return;
        }

        log.info("Найдено {} неотправленных сообщений в Inbox. Начинаем отправку...", pendingRecords.size());

        for (SmsInbox sms : pendingRecords) {
            try {
                log.info("Обработано событие: Key: <{}>, Payload: <{}>, topic: <{}>",
                        sms.getKey(), sms.getValue(), sms.getTopic());
                sms.setProcessed(true);
            } catch (Exception e) {
                sms.setAttempt(sms.getAttempt() + 1);
                log.error("Ошибка обработки SMS с Key: <{}>. Попытка №{}", sms.getKey(), sms.getAttempt(), e);
            }
            smsInboxRepository.saveAll(pendingRecords);
        }

    }

    @Scheduled(fixedDelayString = "${inbox.delay-ms}")
    public void processEmailInbox() {
        List<EmailInbox> pendingRecords = emailInboxRepository
                .findByProcessedFalseOrderByCreatedAtAsc(PageRequest.of(0, batchSize));

        if (pendingRecords.isEmpty()) {
            return;
        }

        log.info("Найдено {} неотправленных сообщений в Email Inbox. Начинаем отправку...", pendingRecords.size());

        for (EmailInbox email : pendingRecords) {
            try {
                log.info("Обработано событие: Key: <{}>, Payload: <{}>, topic: <{}>",
                        email.getKey(), email.getValue(), email.getTopic());
                email.setProcessed(true);
            } catch (Exception e) {
                email.setAttempt(email.getAttempt() + 1);
                log.error("Ошибка обработки Email с Key: <{}>. Попытка №{}", email.getKey(), email.getAttempt(), e);
            }
        }
        emailInboxRepository.saveAll(pendingRecords);
    }

    @Scheduled(fixedDelayString = "${inbox.delay-ms}")
    public void processPushInbox() {
        List<PushInbox> pendingRecords = pushInboxRepository
                .findByProcessedFalseOrderByCreatedAtAsc(PageRequest.of(0, batchSize));

        if (pendingRecords.isEmpty()) {
            return;
        }

        log.info("Найдено {} неотправленных сообщений в Push Inbox. Начинаем отправку...", pendingRecords.size());

        for (PushInbox push : pendingRecords) {
            try {
                log.info("Обработано событие: Key: <{}>, Payload: <{}>, topic: <{}>",
                        push.getKey(), push.getValue(), push.getTopic());
                push.setProcessed(true);
            } catch (Exception e) {
                push.setAttempt(push.getAttempt() + 1);
                log.error("Ошибка обработки Push с Key: <{}>. Попытка №{}", push.getKey(), push.getAttempt(), e);
            }
        }
        pushInboxRepository.saveAll(pendingRecords);
    }

    @Scheduled(fixedDelayString = "${inbox.delay-ms}")
    public void processTelegramInbox() {
        List<TelegramInbox> pendingRecords = telegramInboxRepository
                .findByProcessedFalseOrderByCreatedAtAsc(PageRequest.of(0, batchSize));

        if (pendingRecords.isEmpty()) {
            return;
        }

        log.info("Найдено {} неотправленных сообщений в Telegram Inbox. Начинаем отправку...", pendingRecords.size());

        for (TelegramInbox tg : pendingRecords) {
            try {
                log.info("Обработано событие: Key: <{}>, Payload: <{}>, topic: <{}>",
                        tg.getKey(), tg.getValue(), tg.getTopic());
                tg.setProcessed(true);
            } catch (Exception e) {
                tg.setAttempt(tg.getAttempt() + 1);
                log.error("Ошибка обработки Telegram с Key: <{}>. Попытка №{}", tg.getKey(), tg.getAttempt(), e);
            }
        }
        telegramInboxRepository.saveAll(pendingRecords);
    }
}
