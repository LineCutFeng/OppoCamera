package com.oplus.vfxsdk.naive.coe.engine.Event;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes4.dex */
public class Event {
    protected String m_name;
    protected EventType m_type;

    /* loaded from: classes4.dex */
    public enum EventType {
        NONE,
        TOUCH,
        UNIFORM,
        UPDATE_MESH,
        MESSAGE,
        SET_SURFACE,
        SET_VIEWPORT,
        SET_SCREEN_SIZE
    }

    public Event(String str, int i) {
        this.m_type = EventType.NONE;
        this.m_type = fromOrdinal(i);
        this.m_name = str;
    }

    public static EventType fromOrdinal(int i) {
        EventType[] values = EventType.values();
        if (i < 0 || i >= values.length) {
            return EventType.NONE;
        }
        return values[i];
    }

    public String getName() {
        return this.m_name;
    }

    public EventType getType() {
        return this.m_type;
    }

    public void setName(String str) {
        this.m_name = str;
    }

    public void setType(EventType eventType) {
        this.m_type = eventType;
    }

    public Event() {
        this.m_type = EventType.NONE;
    }
}
