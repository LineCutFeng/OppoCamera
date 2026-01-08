package com.oplus.deepthinker.sdk.app.aidl.proton.intentdecision;

import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.k3f;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.u8b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelInfo.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\bH\b\b\u0018\u0000 Y2\u00020\u0001:\u0001YBç\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012\u0012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012\u0012\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012¢\u0006\u0002\u0010\u0017J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010F\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012HÆ\u0003J\u0017\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012HÆ\u0003J\u0017\u0010H\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012HÆ\u0003J\u0017\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012HÆ\u0003J\u0017\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012HÆ\u0003J\u0010\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010.J\t\u0010L\u001a\u00020\u0007HÆ\u0003J\t\u0010M\u001a\u00020\tHÆ\u0003J\t\u0010N\u001a\u00020\u000bHÆ\u0003J\t\u0010O\u001a\u00020\u000bHÆ\u0003J\t\u0010P\u001a\u00020\u0007HÆ\u0003J\t\u0010Q\u001a\u00020\u0007HÆ\u0003J\t\u0010R\u001a\u00020\u0005HÆ\u0003Jð\u0001\u0010S\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00122\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00122\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00122\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00122\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0012HÆ\u0001¢\u0006\u0002\u0010TJ\u0013\u0010U\u001a\u00020\t2\b\u0010V\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010W\u001a\u00020\u0007HÖ\u0001J\t\u0010X\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0018\"\u0004\b\u0019\u0010\u001aR \u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R,\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001c\"\u0004\b(\u0010\u001eR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R,\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010$\"\u0004\b3\u0010&R,\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010$\"\u0004\b5\u0010&R\u001e\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R,\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010$\"\u0004\b;\u0010&R,\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010$\"\u0004\b=\u0010&R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00107\"\u0004\b?\u00109R\u001e\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010*\"\u0004\bA\u0010,R\u001e\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010*\"\u0004\bC\u0010,¨\u0006Z"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/ModelInfo;", "", "modelName", "", "modelVersion", "", "modelSize", "", "isAvailable", "", "trainScore", "", "predictScore", "trainingDays", "trainingTimes", "lastTrainTime", "lastTrainDate", "learningResults", "", "predictPrecisionDetails", "predictRecallDetails", "trainPrecisionDetails", "trainRecallDetails", "(Ljava/lang/String;Ljava/lang/Long;IZDDIIJLjava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "()Z", "setAvailable", "(Z)V", "getLastTrainDate", "()Ljava/lang/String;", "setLastTrainDate", "(Ljava/lang/String;)V", "getLastTrainTime", "()J", "setLastTrainTime", "(J)V", "getLearningResults", "()Ljava/util/Map;", "setLearningResults", "(Ljava/util/Map;)V", "getModelName", "setModelName", "getModelSize", "()I", "setModelSize", "(I)V", "getModelVersion", "()Ljava/lang/Long;", "setModelVersion", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getPredictPrecisionDetails", "setPredictPrecisionDetails", "getPredictRecallDetails", "setPredictRecallDetails", "getPredictScore", "()D", "setPredictScore", "(D)V", "getTrainPrecisionDetails", "setTrainPrecisionDetails", "getTrainRecallDetails", "setTrainRecallDetails", "getTrainScore", "setTrainScore", "getTrainingDays", "setTrainingDays", "getTrainingTimes", "setTrainingTimes", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Long;IZDDIIJLjava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/ModelInfo;", "equals", "other", "hashCode", "toString", "Companion", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ModelInfo {
    public static final Companion Companion = new Companion(null);
    public static final int LEARNING_HAS_HABIT = 1;
    public static final int LEARNING_UNKNOWN = -1;
    public static final int LEARNING_WITHOUT_HABIT = 0;
    @SerializedName("is_available")
    private boolean isAvailable;
    @SerializedName("last_train_date")
    private String lastTrainDate;
    @SerializedName("last_train_time")
    private long lastTrainTime;
    @SerializedName("learning_results")
    private Map<String, Integer> learningResults;
    @SerializedName("model_name")
    private String modelName;
    @SerializedName("model_size")
    private int modelSize;
    @SerializedName("model_version")
    private Long modelVersion;
    @SerializedName("predict_precision_details")
    private Map<String, Double> predictPrecisionDetails;
    @SerializedName("predict_recall_details")
    private Map<String, Double> predictRecallDetails;
    @SerializedName("predict_score")
    private double predictScore;
    @SerializedName("train_precision_details")
    private Map<String, Double> trainPrecisionDetails;
    @SerializedName("train_recall_details")
    private Map<String, Double> trainRecallDetails;
    @SerializedName("train_score")
    private double trainScore;
    @SerializedName("training_days")
    private int trainingDays;
    @SerializedName("training_times")
    private int trainingTimes;

    /* compiled from: ModelInfo.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/oplus/deepthinker/sdk/app/aidl/proton/intentdecision/ModelInfo$Companion;", "", "()V", "LEARNING_HAS_HABIT", "", "LEARNING_UNKNOWN", "LEARNING_WITHOUT_HABIT", "com.oplus.deepthinker.sdk_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ModelInfo() {
        this(null, null, 0, false, 0.0d, 0.0d, 0, 0, 0, null, null, null, null, null, null, 32767, null);
    }

    public final String component1() {
        return this.modelName;
    }

    public final String component10() {
        return this.lastTrainDate;
    }

    public final Map<String, Integer> component11() {
        return this.learningResults;
    }

    public final Map<String, Double> component12() {
        return this.predictPrecisionDetails;
    }

    public final Map<String, Double> component13() {
        return this.predictRecallDetails;
    }

    public final Map<String, Double> component14() {
        return this.trainPrecisionDetails;
    }

    public final Map<String, Double> component15() {
        return this.trainRecallDetails;
    }

    public final Long component2() {
        return this.modelVersion;
    }

    public final int component3() {
        return this.modelSize;
    }

    public final boolean component4() {
        return this.isAvailable;
    }

    public final double component5() {
        return this.trainScore;
    }

    public final double component6() {
        return this.predictScore;
    }

    public final int component7() {
        return this.trainingDays;
    }

    public final int component8() {
        return this.trainingTimes;
    }

    public final long component9() {
        return this.lastTrainTime;
    }

    public final ModelInfo copy(String str, Long l, int i, boolean z, double d, double d2, int i2, int i3, long j, String str2, Map<String, Integer> map, Map<String, Double> map2, Map<String, Double> map3, Map<String, Double> map4, Map<String, Double> map5) {
        return new ModelInfo(str, l, i, z, d, d2, i2, i3, j, str2, map, map2, map3, map4, map5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModelInfo)) {
            return false;
        }
        ModelInfo modelInfo = (ModelInfo) obj;
        if (Intrinsics.areEqual(this.modelName, modelInfo.modelName) && Intrinsics.areEqual(this.modelVersion, modelInfo.modelVersion) && this.modelSize == modelInfo.modelSize && this.isAvailable == modelInfo.isAvailable && Intrinsics.areEqual((Object) Double.valueOf(this.trainScore), (Object) Double.valueOf(modelInfo.trainScore)) && Intrinsics.areEqual((Object) Double.valueOf(this.predictScore), (Object) Double.valueOf(modelInfo.predictScore)) && this.trainingDays == modelInfo.trainingDays && this.trainingTimes == modelInfo.trainingTimes && this.lastTrainTime == modelInfo.lastTrainTime && Intrinsics.areEqual(this.lastTrainDate, modelInfo.lastTrainDate) && Intrinsics.areEqual(this.learningResults, modelInfo.learningResults) && Intrinsics.areEqual(this.predictPrecisionDetails, modelInfo.predictPrecisionDetails) && Intrinsics.areEqual(this.predictRecallDetails, modelInfo.predictRecallDetails) && Intrinsics.areEqual(this.trainPrecisionDetails, modelInfo.trainPrecisionDetails) && Intrinsics.areEqual(this.trainRecallDetails, modelInfo.trainRecallDetails)) {
            return true;
        }
        return false;
    }

    public final String getLastTrainDate() {
        return this.lastTrainDate;
    }

    public final long getLastTrainTime() {
        return this.lastTrainTime;
    }

    public final Map<String, Integer> getLearningResults() {
        return this.learningResults;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final int getModelSize() {
        return this.modelSize;
    }

    public final Long getModelVersion() {
        return this.modelVersion;
    }

    public final Map<String, Double> getPredictPrecisionDetails() {
        return this.predictPrecisionDetails;
    }

    public final Map<String, Double> getPredictRecallDetails() {
        return this.predictRecallDetails;
    }

    public final double getPredictScore() {
        return this.predictScore;
    }

    public final Map<String, Double> getTrainPrecisionDetails() {
        return this.trainPrecisionDetails;
    }

    public final Map<String, Double> getTrainRecallDetails() {
        return this.trainRecallDetails;
    }

    public final double getTrainScore() {
        return this.trainScore;
    }

    public final int getTrainingDays() {
        return this.trainingDays;
    }

    public final int getTrainingTimes() {
        return this.trainingTimes;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String str = this.modelName;
        int i8 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i9 = i * 31;
        Long l = this.modelVersion;
        if (l == null) {
            i2 = 0;
        } else {
            i2 = l.hashCode();
        }
        int a2 = l65.a(this.modelSize, (i9 + i2) * 31, 31);
        boolean z = this.isAvailable;
        if (z) {
            z = true;
        }
        int i10 = z ? 1 : 0;
        int i11 = z ? 1 : 0;
        int i12 = z ? 1 : 0;
        int a3 = u8b.a(this.lastTrainTime, l65.a(this.trainingTimes, l65.a(this.trainingDays, k3f.a(this.predictScore, k3f.a(this.trainScore, (a2 + i10) * 31, 31), 31), 31), 31), 31);
        String str2 = this.lastTrainDate;
        if (str2 == null) {
            i3 = 0;
        } else {
            i3 = str2.hashCode();
        }
        int i13 = (a3 + i3) * 31;
        Map<String, Integer> map = this.learningResults;
        if (map == null) {
            i4 = 0;
        } else {
            i4 = map.hashCode();
        }
        int i14 = (i13 + i4) * 31;
        Map<String, Double> map2 = this.predictPrecisionDetails;
        if (map2 == null) {
            i5 = 0;
        } else {
            i5 = map2.hashCode();
        }
        int i15 = (i14 + i5) * 31;
        Map<String, Double> map3 = this.predictRecallDetails;
        if (map3 == null) {
            i6 = 0;
        } else {
            i6 = map3.hashCode();
        }
        int i16 = (i15 + i6) * 31;
        Map<String, Double> map4 = this.trainPrecisionDetails;
        if (map4 == null) {
            i7 = 0;
        } else {
            i7 = map4.hashCode();
        }
        int i17 = (i16 + i7) * 31;
        Map<String, Double> map5 = this.trainRecallDetails;
        if (map5 != null) {
            i8 = map5.hashCode();
        }
        return i17 + i8;
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final void setAvailable(boolean z) {
        this.isAvailable = z;
    }

    public final void setLastTrainDate(String str) {
        this.lastTrainDate = str;
    }

    public final void setLastTrainTime(long j) {
        this.lastTrainTime = j;
    }

    public final void setLearningResults(Map<String, Integer> map) {
        this.learningResults = map;
    }

    public final void setModelName(String str) {
        this.modelName = str;
    }

    public final void setModelSize(int i) {
        this.modelSize = i;
    }

    public final void setModelVersion(Long l) {
        this.modelVersion = l;
    }

    public final void setPredictPrecisionDetails(Map<String, Double> map) {
        this.predictPrecisionDetails = map;
    }

    public final void setPredictRecallDetails(Map<String, Double> map) {
        this.predictRecallDetails = map;
    }

    public final void setPredictScore(double d) {
        this.predictScore = d;
    }

    public final void setTrainPrecisionDetails(Map<String, Double> map) {
        this.trainPrecisionDetails = map;
    }

    public final void setTrainRecallDetails(Map<String, Double> map) {
        this.trainRecallDetails = map;
    }

    public final void setTrainScore(double d) {
        this.trainScore = d;
    }

    public final void setTrainingDays(int i) {
        this.trainingDays = i;
    }

    public final void setTrainingTimes(int i) {
        this.trainingTimes = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ModelInfo(modelName=");
        sb.append((Object) this.modelName);
        sb.append(", modelVersion=");
        sb.append(this.modelVersion);
        sb.append(", modelSize=");
        sb.append(this.modelSize);
        sb.append(", isAvailable=");
        sb.append(this.isAvailable);
        sb.append(", trainScore=");
        sb.append(this.trainScore);
        sb.append(", predictScore=");
        sb.append(this.predictScore);
        sb.append(", trainingDays=");
        sb.append(this.trainingDays);
        sb.append(", trainingTimes=");
        sb.append(this.trainingTimes);
        sb.append(", lastTrainTime=");
        sb.append(this.lastTrainTime);
        sb.append(", lastTrainDate=");
        sb.append((Object) this.lastTrainDate);
        sb.append(", learningResults=");
        sb.append(this.learningResults);
        sb.append(", predictPrecisionDetails=");
        sb.append(this.predictPrecisionDetails);
        sb.append(", predictRecallDetails=");
        sb.append(this.predictRecallDetails);
        sb.append(", trainPrecisionDetails=");
        sb.append(this.trainPrecisionDetails);
        sb.append(", trainRecallDetails=");
        return q15.b(sb, this.trainRecallDetails, ')');
    }

    public ModelInfo(String str, Long l, int i, boolean z, double d, double d2, int i2, int i3, long j, String str2, Map<String, Integer> map, Map<String, Double> map2, Map<String, Double> map3, Map<String, Double> map4, Map<String, Double> map5) {
        this.modelName = str;
        this.modelVersion = l;
        this.modelSize = i;
        this.isAvailable = z;
        this.trainScore = d;
        this.predictScore = d2;
        this.trainingDays = i2;
        this.trainingTimes = i3;
        this.lastTrainTime = j;
        this.lastTrainDate = str2;
        this.learningResults = map;
        this.predictPrecisionDetails = map2;
        this.predictRecallDetails = map3;
        this.trainPrecisionDetails = map4;
        this.trainRecallDetails = map5;
    }

    public /* synthetic */ ModelInfo(String str, Long l, int i, boolean z, double d, double d2, int i2, int i3, long j, String str2, Map map, Map map2, Map map3, Map map4, Map map5, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? null : l, (i4 & 4) != 0 ? 0 : i, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? 0.0d : d, (i4 & 32) == 0 ? d2 : 0.0d, (i4 & 64) != 0 ? 0 : i2, (i4 & 128) == 0 ? i3 : 0, (i4 & 256) != 0 ? 0 : j, (i4 & 512) != 0 ? null : str2, (i4 & 1024) != 0 ? null : map, (i4 & 2048) != 0 ? null : map2, (i4 & 4096) != 0 ? null : map3, (i4 & 8192) != 0 ? null : map4, (i4 & 16384) != 0 ? null : map5);
    }
}
