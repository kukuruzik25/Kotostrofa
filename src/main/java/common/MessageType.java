package common;

public enum MessageType {
    JOIN,
    SELECT_DNA,
    SET_TEMPERATURE,
    SET_HUMIDITY,
    START_INCUBATION,
    FIX_ANOMALY,
    READY,

    ROLE,
    ORDER,
    STATE_UPDATE,
    ANOMALY,
    RESULT,
    GAME_OVER,
    ERROR
}