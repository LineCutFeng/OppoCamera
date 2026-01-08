package org.junit.experimental.max;

import com.oplus.aiunit.vision.q7j;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import org.junit.runner.Description;

/* loaded from: classes3.dex */
public class MaxHistory implements Serializable {
    private static final long serialVersionUID = 1;
    private final Map<String, Long> fDurations = new HashMap();
    private final Map<String, Long> fFailureTimestamps = new HashMap();
    private final File fHistoryStore;

    /* loaded from: classes3.dex */
    public final class a extends q7j {
        public a() {
            System.currentTimeMillis();
            new HashMap();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Comparator<Description> {
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(Description description, Description description2) {
            Description description3 = description;
            Description description4 = description2;
            MaxHistory maxHistory = MaxHistory.this;
            if (maxHistory.isNewTest(description3)) {
                return -1;
            }
            if (maxHistory.isNewTest(description4)) {
                return 1;
            }
            Long failureTimestamp = maxHistory.getFailureTimestamp(description4);
            if (failureTimestamp == null) {
                failureTimestamp = 0L;
            }
            long failureTimestamp2 = maxHistory.getFailureTimestamp(description3);
            if (failureTimestamp2 == null) {
                failureTimestamp2 = 0L;
            }
            int compareTo = failureTimestamp.compareTo(failureTimestamp2);
            if (compareTo != 0) {
                return compareTo;
            }
            return maxHistory.getTestDuration(description3).compareTo(maxHistory.getTestDuration(description4));
        }
    }

    private MaxHistory(File file) {
        this.fHistoryStore = file;
    }

    public static MaxHistory forFolder(File file) {
        if (file.exists()) {
            try {
                return readHistory(file);
            } catch (CouldNotReadCoreException e) {
                e.printStackTrace();
                file.delete();
            }
        }
        return new MaxHistory(file);
    }

    private static MaxHistory readHistory(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            MaxHistory maxHistory = (MaxHistory) objectInputStream.readObject();
            objectInputStream.close();
            fileInputStream.close();
            return maxHistory;
        } catch (Exception e) {
            throw new CouldNotReadCoreException(e);
        }
    }

    /* access modifiers changed from: private */
    public void save() {
        Throwable th;
        ObjectOutputStream objectOutputStream = null;
        try {
            ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new FileOutputStream(this.fHistoryStore));
            try {
                objectOutputStream2.writeObject(this);
                objectOutputStream2.close();
            } catch (Throwable th2) {
                th = th2;
                objectOutputStream = objectOutputStream2;
                if (objectOutputStream != null) {
                    objectOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public Long getFailureTimestamp(Description description) {
        return this.fFailureTimestamps.get(description.toString());
    }

    public Long getTestDuration(Description description) {
        return this.fDurations.get(description.toString());
    }

    public boolean isNewTest(Description description) {
        return !this.fDurations.containsKey(description.toString());
    }

    public q7j listener() {
        return new a();
    }

    public void putTestDuration(Description description, long j) {
        this.fDurations.put(description.toString(), Long.valueOf(j));
    }

    public void putTestFailureTimestamp(Description description, long j) {
        this.fFailureTimestamps.put(description.toString(), Long.valueOf(j));
    }

    public Comparator<Description> testComparator() {
        return new b();
    }
}
