package com.axtel.tools.attachment_migrator.service;

import com.axtel.tools.attachment_migrator.dto.VolumePathInfo;

public interface VolumePathService {

    /**
     * Calcula y devuelve la siguiente ruta disponible para almacenar un archivo.
     *
     * @return Información completa de la ruta y nombre de archivo.
     */
    VolumePathInfo getNextAvailablePath();
}
