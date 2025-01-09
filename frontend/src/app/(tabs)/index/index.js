import { FlatList, View } from "react-native";
import { Button, TextInput, Text } from "react-native-paper";
import React, { useEffect, useRef, useState } from "react";
import MovieCard from "../../../components/MovieCard";
import { ApiUrl } from "../../../constants/ApiUrl";
export default function index() {

    const [movies, setMovies] = useState([]);
    const [page, setPage] = useState(0);
    const [pageSize, setPageSize] = useState(5);
    const [search, setSearch] = useState("");
    const currentSearch = useRef(""); // to avoid race conditions



    useEffect(() => {
        const searchParam = search ? `&search=${search}` : "";
        currentSearch.current = search;
        fetch(`/api/movies?page=${page}&size=${pageSize}${searchParam}`)
            .then((res) => res.json())
            .then((data) => {
                if (currentSearch.current === search) {
                    if (page === 0) {
                        setMovies(data.content);
                    } else {
                        setMovies((prevMovies) => [...prevMovies, ...data.content]);
                    }
                }
            })
            .catch((error) => console.error(error));
    }, [page, pageSize, search]);

    const handleSearch = (text) => {
        setSearch(text);
        setMovies([]); // Clear movies when a new search is performed
        setPage(0); // Reset page to 0 when a new search is performed
    };

    return (
        <View style={{ flex: 1, margin: 16 }}>
            <TextInput
                label="Search"
                value={search}
                onChangeText={handleSearch}
                style={{ marginBottom: 16 }}
            />
            <FlatList
                data={movies}
                renderItem={MovieCard}
                keyExtractor={(item) => item.id.toString()}
                onEndReached={() => setPage((prevPage) => prevPage + 1)}
                onEndReachedThreshold={0.5}
            />
        </View>
    );
}
