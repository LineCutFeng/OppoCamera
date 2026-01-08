package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.Bundleable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.cfi;

/* loaded from: classes.dex */
public abstract class Rating implements Bundleable {
    static final int RATING_TYPE_HEART;
    static final int RATING_TYPE_PERCENTAGE;
    static final int RATING_TYPE_STAR;
    static final int RATING_TYPE_THUMB;
    static final int RATING_TYPE_UNSET;
    static final float RATING_UNSET;
    static final String FIELD_RATING_TYPE = Util.intToStringMaxRadix(0);
    @UnstableApi
    public static final Bundleable.Creator<Rating> CREATOR = new cfi();

    public static Rating fromBundle(Bundle bundle) {
        int i = bundle.getInt(FIELD_RATING_TYPE, -1);
        if (i == 0) {
            return HeartRating.CREATOR.fromBundle(bundle);
        }
        if (i == 1) {
            return PercentageRating.CREATOR.fromBundle(bundle);
        }
        if (i == 2) {
            return StarRating.CREATOR.fromBundle(bundle);
        }
        if (i == 3) {
            return ThumbRating.CREATOR.fromBundle(bundle);
        }
        throw new IllegalArgumentException(bic.a("Unknown RatingType: ", i));
    }

    public abstract boolean isRated();
}
