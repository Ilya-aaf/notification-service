package com.itm.space.ilyaaaf.notificationservice.listener;

import com.itm.space.ilyaaaf.notificationservice.repository.EmailInboxRepository;
import com.itm.space.ilyaaaf.notificationservice.repository.PushInboxRepository;
import com.itm.space.ilyaaaf.notificationservice.repository.SmsInboxRepository;
import com.itm.space.ilyaaaf.notificationservice.repository.TelegramInboxRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class NotificationConsumer {

    private final SmsInboxRepository smsInboxRepository;
    private final EmailInboxRepository emailInboxRepository;
    private final PushInboxRepository pushInboxRepository;
    private final TelegramInboxRepository telegramInboxRepository;

}
