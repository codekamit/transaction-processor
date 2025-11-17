package com.orm.learn_orm.service;

import com.orm.learn_orm.dto.ClientPreferenceDTO;
import com.orm.learn_orm.dto.FundGroupDTO;
import com.orm.learn_orm.enums.Currency;
import com.orm.learn_orm.enums.SettlementLevel;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

@Log4j2
@Service
@AllArgsConstructor
public class ClientPrefTestService {

    private final ClientPreferenceService clientPreferenceService;

    public void testRaceConditionDeactivate() throws Throwable {
        try {
            CompletableFuture<Void> future1 = CompletableFuture.runAsync(clientPreferenceService::deactivateClientPreferenceWithRetry);
            CompletableFuture<Void> future2 = CompletableFuture.runAsync(clientPreferenceService::deactivateClientPreferenceWithRetry);

            CompletableFuture.allOf(future1, future2).join();

        } catch (CompletionException ex) {
            log.info(ex.getCause().getMessage());
            throw ex.getCause();
        }
    }

    public void testRaceConditionActivate() throws Throwable {
        try {
            CompletableFuture<Void> future1 = CompletableFuture.runAsync(clientPreferenceService::activateClientPreferenceWithRetry);
            CompletableFuture<Void> future2 = CompletableFuture.runAsync(clientPreferenceService::activateClientPreferenceWithRetry);

            CompletableFuture.allOf(future1, future2).join();

        } catch (CompletionException ex) {
            log.info(ex.getCause().getMessage());
            throw ex.getCause();
        }
    }

    public void testRaceConditionCreate() throws Throwable {
        Map<String, String> fundMap = Map.of("SAMSUNG", "LIMA");
        ClientPreferenceDTO clientPreferenceDTO = ClientPreferenceDTO.builder()
                .clientName("SAMSUNG")
                .currency(Currency.USD)
                .netting(true)
                .settlementLevel(SettlementLevel.CLIENT)
                .fundGroup(FundGroupDTO.builder()
                        .fundMap(fundMap)
                        .build())
                .build();
        try {
            CompletableFuture<Void> future1 = CompletableFuture.runAsync(() -> clientPreferenceService.createClientPreferenceWithRetry(clientPreferenceDTO));
            CompletableFuture<Void> future2 = CompletableFuture.runAsync(() -> clientPreferenceService.createClientPreferenceWithRetry(clientPreferenceDTO));

            CompletableFuture.allOf(future1, future2).join();

        } catch (CompletionException ex) {
            log.info(ex.getCause().getMessage());
            throw ex.getCause();
        }
    }


}
