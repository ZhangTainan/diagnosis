import axios from "./axios-instance";

export function list(page, size, keyword) {
  return axios.get("/schedule/list", {
    params: {
      page,
      size,
      keyword,
    },
  });
}
export function listByDoctor(page, size, keyword, doctorId) {
  return axios.get("/schedule/listByDoctor", {
    params: {
      page,
      size,
      keyword,
      doctorId,
    },
  });
}

export function get(id, number) {
  return axios.get("/schedule/get", {
    params: {
      id,
      number,
    },
  });
}

export function add(data) {
  return axios.post("/schedule/add", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function update(data) {
  return axios.patch("/schedule/update", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function del(id) {
  return axios.delete("/schedule/delete", {
    params: {
      id,
    },
  });
}