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

import com.sun.jdi.VirtualMachine;
import com.sun.jdi.VirtualMachineManager;
import com.sun.jdi.connect.Connector;
import com.sun.tools.attach.AttachNotSupportedException;
import com.sun.tools.attach.VirtualMachineDescriptor;
import com.sun.tools.attach.spi.AttachProvider;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static com.sun.jdi.Bootstrap.virtualMachineManager;
import static com.sun.tools.attach.VirtualMachine.list;
import static java.lang.Integer.parseInt;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link LocalVirtualMachineTemplate} Test
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see LocalVirtualMachineTemplate
 * @since 1.0.0
 */
public class LocalVirtualMachineTemplateTest {

    @Test
    public void testNew() {
        LocalVirtualMachineTemplate localVirtualMachineTemplate = new LocalVirtualMachineTemplate();
        String processId = localVirtualMachineTemplate.getProcessId();
        assertNotNull(processId);
        assertTrue(parseInt(processId) >= 0);
    }

    @Test
    public void testExecute() throws IOException, AttachNotSupportedException {
        LocalVirtualMachineTemplate localVirtualMachineTemplate = new LocalVirtualMachineTemplate();

        AttachProvider result = localVirtualMachineTemplate.execute(
                (HotSpotVirtualMachineCallback<AttachProvider>) virtualMachine -> virtualMachine.provider());

        assertNotNull(result);
    }

    @Test
    public void testAllConnectors() {
        VirtualMachineManager virtualMachineManager = virtualMachineManager();
        List<Connector> allConnectors = virtualMachineManager.allConnectors();
        List<VirtualMachine> connectedVirtualMachines = virtualMachineManager.connectedVirtualMachines();
        assertFalse(allConnectors.isEmpty());
        assertTrue(connectedVirtualMachines.isEmpty());
    }

    @Test
    public void testListVirtualMachines() {
        for (VirtualMachineDescriptor descriptor : list()) {
            System.out.println(descriptor);
        }
    }

}
