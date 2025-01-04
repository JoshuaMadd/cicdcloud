import React, {useEffect, useState} from "react";
import {FlatList, StyleSheet, View} from "react-native";
import {ActivityIndicator, Button, Card, IconButton, Text, TextInput} from "react-native-paper";
import {Link, useLocalSearchParams} from "expo-router";
import { ApiUrl } from "../../../constants/ApiUrl";

export default function movieID() {

    const id = useLocalSearchParams().movieID;
    console.log(id);

    const [movie, setMovie] = useState(null);
    const [newComment, setNewComment] = useState('');
    const [rating, setRating] = useState(''); // Input for the rating
    const [comments, setComments] = useState([]); // To hold the current list of reviews

    useEffect(() => {
        fetch(`${ApiUrl}/api/movies/${id}/reviews`)
            .then((res) => res.json())
            .then((data) => {
                setMovie(data);
                setComments(data.reviews); // Initialize the comments state
            })
            .catch((error) => console.error(error));
    }, [id]);

    const handleAddComment = async () => {
        if (rating.trim() === '') {
            alert('Please fill in the rating.');
            return;
        }

        const ratingValue = parseInt(rating, 10);
        if (isNaN(ratingValue) || ratingValue < 1 || ratingValue > 10) {
            alert('Please enter a valid rating between 1 and 10.');
            return;
        }

        const newReview = {
            movieId: parseInt(id, 10), // Ensure the movie ID is an integer
            rating: ratingValue, // Ensure the rating is an integer
            opinion: newComment || null, // Allow null for the comment
        };

        try {
            const response = await fetch(`${ApiUrl}/api/reviewers/5/reviews`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(newReview),
            });

            if (response.ok) {
                console.log('Review added successfully.');

                // Update the local comments state to include the new review
                setComments([...comments, { ...newReview, reviewer: 'You', reviewerId: 5 }]);
                setNewComment(''); // Clear the input field
                setRating(''); // Clear the rating input
            } else {
                console.error('Failed to add review. Status:', response.status);
                alert('Failed to add review. Please try again.');
            }
        } catch (error) {
            console.error('Error adding review:', error);
            alert('An error occurred while adding the review. Please try again.');
        }
    };

    if (!movie) {
        return (
            <View style={styles.loadingContainer}>
                <ActivityIndicator size="large" />
                <Text>Loading...</Text>
            </View>
        );
    }

    // Render each review in the list
    const renderReview = ({ item }) => (
            <Card style={styles.reviewContainer}>
                <Card.Content>
                    <Link href={`../reviewer/${item.reviewerId}`} relativeToDirectory>
                        <Text style={styles.reviewer}>{item.reviewer}</Text>
                    </Link>
                  <Text style={styles.reviewRating}>Rating: {item.rating}/10</Text>
                  {item.opinion && <Text style={styles.reviewOpinion}>"{item.opinion}"</Text>}
             </Card.Content>
            </Card>

    );

    return (
        <View style={styles.container}>
            <IconButton icon="movie" size={50} />
            <Text style={styles.title}>{movie.title}</Text>
            <Text style={styles.text}>Directed by: {movie.director}</Text>
            <Text style={styles.text}>Release Date: {movie.releaseDate}</Text>
            <Text style={styles.text}>Duration: {movie.durationInMinutes} minutes</Text>

            {/* Render the reviews */}
            <FlatList
                data={comments}
                renderItem={renderReview}
                keyExtractor={(item, index) => index.toString()}
                style={styles.reviewsList}
            />

            {/* Add Comment Section */}
            <View style={styles.addCommentContainer}>
                <TextInput
                    label="Add a comment"
                    value={newComment}
                    onChangeText={setNewComment}
                    mode="outlined"
                    style={styles.textInput}
                />
                <TextInput
                    label="Rating (1-10)"
                    value={rating}
                    onChangeText={setRating}
                    mode="outlined"
                    keyboardType="numeric"
                    style={styles.textInput}
                />
                <Button
                    mode="contained"
                    onPress={handleAddComment}
                    style={styles.addButton}
                >
                    Post
                </Button>
            </View>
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
    loadingContainer: {
        flex: 1,
        justifyContent: 'center',
        alignItems: 'center',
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
    reviewer: {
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
    addCommentContainer: {
        flexDirection: 'column',
        marginTop: 16,
        width: '100%',
    },
    textInput: {
        marginBottom: 8,
        width: '100%',
    },
    addButton: {
        height: 50,
        justifyContent: 'center',
    },
});
