/*
 * JBoss, Home of Professional Open Source
 * Copyright 2011, Red Hat, Inc. and individual contributors
 * Copyright 2019, Mobius Software LTD and individual contributors
 * by the @authors tag. See the copyright.txt in the distribution for a
 * full listing of individual contributors.
 *
 * This is free software; you can redistribute it and/or modify it
 * under the terms of the GNU Lesser General Public License as
 * published by the Free Software Foundation; either version 2.1 of
 * the License, or (at your option) any later version.
 *
 * This software is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this software; if not, write to the Free
 * Software Foundation, Inc., 51 Franklin St, Fifth Floor, Boston, MA
 * 02110-1301 USA, or see the FSF site: http://www.fsf.org.
 */

package org.restcomm.protocols.ss7.m3ua.impl;

import static org.junit.Assert.assertEquals;

import org.junit.Test;
import org.restcomm.protocols.ss7.mtp.Mtp3StatusCause;

/**
 * Checks mapping of M3UA DUPU Unavailability Cause (RFC 4666 3.4.5) to MTP3 status cause
 */
public class DupuCauseMappingTest {

    @Test
    public void testCauseMapping() {
        assertEquals(Mtp3StatusCause.UserPartUnavailability_Unknown, SignalingNetworkManagementHandler.getMtp3StatusCause(0));
        assertEquals(Mtp3StatusCause.UserPartUnavailability_UnequippedRemoteUser,
                SignalingNetworkManagementHandler.getMtp3StatusCause(1));
        assertEquals(Mtp3StatusCause.UserPartUnavailability_InaccessibleRemoteUser,
                SignalingNetworkManagementHandler.getMtp3StatusCause(2));
    }

    @Test
    public void testUndefinedCauseIsNeverNull() {
        assertEquals(Mtp3StatusCause.UserPartUnavailability_Unknown, SignalingNetworkManagementHandler.getMtp3StatusCause(5));
    }
}
