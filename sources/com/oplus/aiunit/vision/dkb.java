package com.oplus.aiunit.vision;

import com.coui.appcompat.cardlist.COUICardListHelper;

/* compiled from: AlbumSetFooterScreenFactory.kt */
/* loaded from: classes8.dex */
public final class dkb implements zfj {
    @Override // com.oplus.aiunit.vision.zfj
    public final int a() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.zfj
    public final int b(int i, int i2) {
        if (i2 % 2 == 0) {
            return COUICardListHelper.getPositionInGroup((int) Math.ceil(((double) i) / 2.0d), i2 / 2);
        }
        return COUICardListHelper.getPositionInGroup((int) Math.floor(((double) i) / 2.0d), (i2 - 1) / 2);
    }

    @Override // com.oplus.aiunit.vision.zfj
    public final boolean c(int i, int i2) {
        if (i2 % 2 == 0) {
            if (i2 / 2 != ((int) Math.ceil(((double) i) / 2.0d)) - 1) {
                return true;
            }
            return false;
        } else if ((i2 - 1) / 2 != ((int) Math.floor(((double) i) / 2.0d)) - 1) {
            return true;
        } else {
            return false;
        }
    }
}
