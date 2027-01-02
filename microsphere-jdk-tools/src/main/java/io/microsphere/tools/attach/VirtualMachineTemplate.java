/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.microsphere.tools.attach;

import com.sun.tools.attach.AttachNotSupportedException;
import com.sun.tools.attach.VirtualMachine;

import java.io.IOException;

import static com.sun.tools.attach.VirtualMachine.attach;

/**
 * {@link VirtualMachine} Template Class
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see VirtualMachine
 * @since 1.0.0
 */
public class VirtualMachineTemplate {

    /**
     * Process ID
     */
    private final String processId;

    /**
     * Constructor with {@link Process} ID
     *
     * @param processId
     *         {@link Process} ID
     */
    public VirtualMachineTemplate(String processId) {
        this.processId = processId;
    }

    /**
     * Execute {@link VirtualMachineCallback}
     *
     * @param callback
     *         the {@link VirtualMachineCallback} to execute
     * @param <V>
     *         the type of {@link VirtualMachine}
     * @param <T>
     *         the type of execution result
     * @return the execution result
     * @throws AttachNotSupportedException
     *         if the Java Virtual Machine does not support the attach mechanism
     * @throws IOException
     *         if the attach operation fails
     */
    @SuppressWarnings("unchecked")
    public final <V extends VirtualMachine, T> T execute(VirtualMachineCallback<V, T> callback) throws AttachNotSupportedException, IOException {
        VirtualMachine virtualMachine = null;
        T result = null;
        try {
            virtualMachine = attach(processId);
            result = callback.doInVirtualMachine((V) virtualMachine);
        } finally {
            if (virtualMachine != null) {
                virtualMachine.detach();
            }
        }

        return result;
    }

    /**
     * Get {@link #processId}
     *
     * @return processId
     * @since 1.0.0
     */
    public String getProcessId() {
        return processId;
    }
}
