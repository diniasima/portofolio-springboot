package com.portofolio.portofolio_web.model;

import java.util.List;

public record Profile(String nama, String nim, String programStudi,
                      String foto, String deskripsi, List<String> pendidikan,
                      String email, String github) {}