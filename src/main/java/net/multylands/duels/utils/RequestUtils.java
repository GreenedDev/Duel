package net.multylands.duels.utils;

import net.multylands.duels.object.DuelRequest;
import net.multylands.duels.utils.storage.MemoryStorage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;

public class RequestUtils {
    public static DuelRequest getRequestOfTheDuelPlayerIsIn(UUID playerUUID) {
        for (DuelRequest request : MemoryStorage.inGameDuels) {
            if (request.getSender().equals(playerUUID) || request.getTarget().equals(playerUUID)) {
                return request;
            }
        }
        return null;
    }

    public static boolean isInGame(DuelRequest request) {
        if (request == null) {
            return false;
        }
        return request.getGame().getIsInGame();
    }

    public static DuelRequest getRequestForCommands(UUID receiverUUID, UUID senderUUID) {
        if (MemoryStorage.requestsSenderToReceivers.get(senderUUID) == null) {
            return null;
        }
        for (DuelRequest request : MemoryStorage.requestsSenderToReceivers.get(senderUUID)) {
            if (!(request.getSender().equals(senderUUID) && request.getTarget().equals(receiverUUID))) {
                continue;
            }
            return request;
        }
        return null;
    }


    public static Set<DuelRequest> getRequestsSenderToReceivers(UUID senderUUID, UUID targetUUID) {
        Set<DuelRequest> requestsThatWereAlreadyThereSenderToReceiver = MemoryStorage.requestsSenderToReceivers.get(senderUUID);
        if (requestsThatWereAlreadyThereSenderToReceiver == null) {
            requestsThatWereAlreadyThereSenderToReceiver = new HashSet<>();
        } else {
            //removing the old request that was in map. so that when you add a new one duplicate doesn't happen
            Iterator<DuelRequest> iterator = requestsThatWereAlreadyThereSenderToReceiver.iterator();
            while (iterator.hasNext()) {
                DuelRequest request = iterator.next();
                if (request.getSender().equals(senderUUID) && request.getTarget().equals(targetUUID)) {
                    iterator.remove();
                    break;
                }
            }
        }
        return requestsThatWereAlreadyThereSenderToReceiver;
    }

    public static Set<DuelRequest> getPlayerRequestsS_R(UUID sender) {
        if (MemoryStorage.requestsSenderToReceivers.containsKey(sender)) {
            return MemoryStorage.requestsSenderToReceivers.get(sender);
        }
        return new HashSet<>();
    }
}
