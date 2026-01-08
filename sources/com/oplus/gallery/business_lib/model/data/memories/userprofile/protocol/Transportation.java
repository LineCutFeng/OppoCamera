package com.oplus.gallery.business_lib.model.data.memories.userprofile.protocol;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes8.dex */
public enum Transportation implements WireEnum {
    DRIVE(1),
    BUS(2),
    CYCLE(3),
    WALK(4);
    
    public static final ProtoAdapter<Transportation> ADAPTER = ProtoAdapter.newEnumAdapter(Transportation.class);
    private final int value;

    Transportation(int i) {
        this.value = i;
    }

    public static Transportation fromValue(int i) {
        if (i == 1) {
            return DRIVE;
        }
        if (i == 2) {
            return BUS;
        }
        if (i == 3) {
            return CYCLE;
        }
        if (i != 4) {
            return null;
        }
        return WALK;
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
