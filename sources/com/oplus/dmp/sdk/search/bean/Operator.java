package com.oplus.dmp.sdk.search.bean;

import com.oplus.gallery.questionnaire.data.remote.BuildHeader;

/* loaded from: classes5.dex */
public interface Operator extends Symbol {

    /* loaded from: classes5.dex */
    public static final class AND implements Operator {
        public static final AND INSTANCE = new AND();

        private AND() {
        }

        public String toString() {
            return BuildHeader.CONNECT_CHAR;
        }
    }

    /* loaded from: classes5.dex */
    public static final class ANDSHOULD implements Operator {
        public static final ANDSHOULD INSTANCE = new ANDSHOULD();

        private ANDSHOULD() {
        }

        public String toString() {
            return "&?";
        }
    }

    /* loaded from: classes5.dex */
    public static final class OR implements Operator {
        public static final OR INSTANCE = new OR();

        private OR() {
        }

        public String toString() {
            return "|";
        }
    }
}
