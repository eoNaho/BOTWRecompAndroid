package com.botwrecompandroid;

import android.content.Context;

import java.io.IOException;

/** An import failure whose text lives in strings.xml, so the dialog and the launcher show it in the app's language. */
final class ImportError extends IOException {
    private final int res;
    private final Object[] args;

    ImportError(int res, Object... args) {
        super("import error 0x" + Integer.toHexString(res));
        this.res = res;
        this.args = args;
    }

    String text(Context context) {
        return context.getString(res, args);
    }

    /** The user-facing text of any import failure. */
    static String describe(Context context, Throwable e) {
        if (e instanceof ImportError) return ((ImportError) e).text(context);
        String message = e.getMessage();
        return message == null ? e.toString() : message;
    }
}
