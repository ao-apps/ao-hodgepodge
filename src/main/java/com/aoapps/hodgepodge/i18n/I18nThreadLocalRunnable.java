/*
 * ao-hodgepodge - Reusable Java library of general tools with minimal external dependencies.
 * Copyright (C) 2016, 2021, 2022, 2026  AO Industries, Inc.
 *     support@aoindustries.com
 *     7262 Bull Pen Cir
 *     Mobile, AL 36695
 *
 * This file is part of ao-hodgepodge.
 *
 * ao-hodgepodge is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * ao-hodgepodge is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with ao-hodgepodge.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.aoapps.hodgepodge.i18n;

import com.aoapps.lang.concurrent.ThreadLocalTaskWrapper;
import com.aoapps.lang.concurrent.ThreadLocalsRunnable;
import com.aoapps.lang.i18n.ThreadLocale;
import com.aoapps.lang.i18n.impl.ThreadLocaleImpl;

/**
 * Invokes the provided runnable in the same internationalization context.
 *
 * @see  ThreadLocale
 * @see  BundleLookupThreadContext
 *
 * @deprecated  internationalization context is now automatically maintained via {@link ThreadLocalTaskWrapper}
 */
@Deprecated(forRemoval = true) // TODO: Remove once a new version of ao-concurrent is released
public class I18nThreadLocalRunnable extends ThreadLocalsRunnable {

  /**
   * The set of thread locals that are copied to maintain internationalization context.
   */
  static final ThreadLocal<?>[] i18nThreadLocals = {
      ThreadLocaleImpl.locale, // TODO: Move to ThreadLocale and make private once this class is removed
      BundleLookupThreadContext.threadContext, // TODO: Make private once this class is removed
      EditableResourceBundle.currentThreadSettings // TODO: Make private once this class is removed
  };

  public I18nThreadLocalRunnable(Runnable task) {
    super(task, i18nThreadLocals);
  }
}
