import React, { useEffect, useState } from "react";
import { FlatList, StyleSheet, View } from "react-native";
import {ActivityIndicator, Card, IconButton, Text} from "react-native-paper";
import { useLocalSearchParams } from "expo-router";
import { ApiUrl } from "../../../../constants/ApiUrl";

export default function reviewerID() {
    const id = useLocalSearchParams().reviewerID;
    console.log(id);

    const [reviews, setReviews] = useState([]);
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        fetch(`${ApiUrl}/api/reviewers/${id}/reviews`)
            .then((res) => res.json())
            .then((data) => {
                setReviews(data.reviews);
                setUser({
                    username: data.username,
                    name: data.name,
                    birthDate: data.birthDate,
                });
                setLoading(false);
            })
            .catch((error) => {
                console.error(error);
                setLoading(false);
            });
    }, [id]);

    if (loading) {
        return (
            <View style={styles.loadingContainer}>
                <ActivityIndicator size="large" />
                <Text>Loading...</Text>
            </View>
        );
    }

    const renderReview = ({ item }) => (
        <Card style={styles.reviewContainer}>
            <Card.Content>
                <Text style={styles.movieTitle}>{item.movie}</Text>
                <Text style={styles.reviewRating}>Rating: {item.rating}/10</Text>
                {item.opinion && <Text style={styles.reviewOpinion}>"{item.opinion}"</Text>}
            </Card.Content>
        </Card>
    );

    return (
        <View style={styles.container}>
            <IconButton icon="account" size={50} />
            <Text style={styles.title}>{user.username}</Text>
            <Text style={styles.text}>Real name: {user.name}</Text>
            <Text style={styles.text}>Date of birth: {user.birthDate}</Text>
            <FlatList
                data={reviews}
                renderItem={renderReview}
                keyExtractor={(item, index) => index.toString()}
                style={styles.reviewsList}
            />
        </View>
    );
}

const styles = StyleSheet.create({
    container: {
        flex: 1,
        justifyContent: 'flex-start',
        alignItems: 'center',
        padding: 16,
    },
    title: {
        fontSize: 24,
        fontWeight: 'bold',
        marginBottom: 16,
    },
    text: {
        fontSize: 16,
        marginBottom: 8,
    },
    loadingContainer: {
        flex: 1,
        justifyContent: 'center',
        alignItems: 'center',
    },
    reviewsList: {
        marginTop: 20,
        width: '100%',
    },
    reviewContainer: {
        marginBottom: 16,
        padding: 8,
        borderRadius: 8,
        shadowColor: '#000',
        shadowOffset: { width: 0, height: 2 },
        shadowOpacity: 0.1,
        shadowRadius: 5,
    },
    movieTitle: {
        fontSize: 18,
        fontWeight: 'bold',
    },
    reviewRating: {
        fontSize: 17,
        color: '#888',
    },
    reviewOpinion: {
        fontSize: 16,
        fontStyle: 'italic',
        marginTop: 4,
    },
});